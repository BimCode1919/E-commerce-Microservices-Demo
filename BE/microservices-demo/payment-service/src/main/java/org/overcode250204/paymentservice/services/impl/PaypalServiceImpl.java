package org.overcode250204.paymentservice.services.impl;

import com.paypal.api.payments.*;
import com.paypal.base.rest.APIContext;
import com.paypal.base.rest.PayPalRESTException;
import lombok.RequiredArgsConstructor;
import org.overcode250204.orderservice_common.events.OrderCancelledEvent;
import org.overcode250204.orderservice_common.events.PaymentEvent;
import org.overcode250204.paymentservice.dtos.PaymentDTO;
import org.overcode250204.paymentservice.entities.PaymentEntity;

import org.overcode250204.paymentservice.exception.ResourceNotFoundException;
import org.overcode250204.paymentservice.kafka.PaymentEventProducer;
import org.overcode250204.paymentservice.repository.PaymentRepository;
import org.overcode250204.paymentservice.services.PaypalService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaypalServiceImpl implements PaypalService {

    private final APIContext apiContext;
    private final PaymentEventProducer paymentEventProducer;
    private final PaymentRepository paymentRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    @Override
    public PaymentDTO createPayment(PaymentDTO req) throws Exception {

        try {
            String amountStr = req.getAmount() != null ? req.getAmount() : "0";
            BigDecimal amountValue = new BigDecimal(amountStr);

            BigDecimal scaledAmount;
            if ("JPY".equalsIgnoreCase(req.getCurrency())) {
                scaledAmount = amountValue.setScale(0, RoundingMode.DOWN);
            } else {
                scaledAmount = amountValue.setScale(2, RoundingMode.HALF_UP);
            }

            if (scaledAmount.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("PayPal amount must be greater than zero");
            }

            String formattedAmount = scaledAmount.toPlainString();

            Amount payAmount = new Amount();
            payAmount.setCurrency(req.getCurrency());
            payAmount.setTotal(formattedAmount);
            Transaction transaction = new Transaction();
            transaction.setInvoiceNumber(req.getOrderNo());
            transaction.setDescription(req.getDescription());
            transaction.setAmount(payAmount);

            List<Transaction> transactions = new ArrayList<>();
            transactions.add(transaction);

            Payer payer = new Payer();
            payer.setPaymentMethod(req.getMethod());

            RedirectUrls redirectUrls = new RedirectUrls();
            redirectUrls.setCancelUrl(req.getCancelUrl() + "?orderNo=" + req.getOrderNo());
            redirectUrls.setReturnUrl(req.getSuccessUrl());


            Payment payment = new Payment();
            payment.setIntent(req.getIntent());
            payment.setPayer(payer);
            payment.setTransactions(transactions);
            payment.setRedirectUrls(redirectUrls);

            Payment createdPayment = payment.create(apiContext);
            String approvalUrl = null;
            String token = null;
            for (Links link : createdPayment.getLinks()) {
                if ("approval_url".equalsIgnoreCase(link.getRel())) {
                    approvalUrl = link.getHref();
                    int tokenIndex = approvalUrl.indexOf("token=");
                    if (tokenIndex != -1) {
                        token = approvalUrl.substring(tokenIndex + 6);
                    }
                    break;
                }
            }

            PaymentEntity entity = PaymentEntity.builder()
                    .paymentId(createdPayment.getId())
                    .orderNo(req.getOrderNo())
                    .token(token)
                    .amount(Double.valueOf(formattedAmount))
                    .currency(req.getCurrency())
                    .status("CREATED")
                    .approvalUrl(approvalUrl)
                    .description(req.getDescription())
                    .build();

            paymentRepository.save(entity);

            return PaymentDTO.builder()
                    .paymentId(createdPayment.getId())
                    .orderNo(req.getOrderNo())
                    .amount(formattedAmount)
                    .currency(req.getCurrency())
                    .status("CREATED")
                    .approvalUrl(approvalUrl)
                    .description(req.getDescription())
                    .build();
        } catch (Exception e) {
            throw new PayPalRESTException(e.getMessage());
        }


    }

    @Override
    public Payment executePayment(String paymentId, String payerId) throws PayPalRESTException {
        Payment payment = new Payment();
        payment.setId(paymentId);

        PaymentExecution execution = new PaymentExecution();
        execution.setPayerId(payerId);

        return payment.execute(apiContext, execution);
    }

    @Override
    public PaymentDTO handleSuccess(String paymentId, String payerId) {

        try {
            Payment payment = executePayment(paymentId, payerId);
            PaymentDTO dto = convertToDTO(payment);

            PaymentEntity entity = paymentRepository.findByOrderNo(dto.getOrderNo())
                    .orElseThrow(() -> new RuntimeException("Payment not found for orderNo: " + dto.getOrderNo()));
            entity.setPaymentId(dto.getPaymentId());
            entity.setPayerId(dto.getPayerId());
            entity.setStatus("PAID");
            PaymentEntity e = paymentRepository.save(entity);
            PaymentEvent event = new PaymentEvent(dto.getOrderNo(), "PAID", "Payment successful", e.getAmount());
            paymentEventProducer.send(event);

            return dto;
        } catch (PayPalRESTException e) {

            throw new RuntimeException("Error executing PayPal payment", e);
        }

    }

    @Override
    public void handleCancel(String orderNo) {
        PaymentEntity entity = paymentRepository.findByOrderNo(orderNo)
                .orElseThrow(() -> new RuntimeException("Payment not found for orderNo: " + orderNo));
        entity.setStatus("FAILED");
        paymentRepository.save(entity);
        PaymentEvent event = new PaymentEvent(orderNo, "FAILED", "Payment canceled by user", null);
        paymentEventProducer.send(event);
    }

    @Override
    public PaymentDTO getPayment(String orderNo) {
        PaymentEntity entity = paymentRepository.findByOrderNo(orderNo)
                .orElseThrow(() -> new RuntimeException("Payment not found for orderNo: " + orderNo));
        return PaymentDTO.builder()
                .paymentId(entity.getPaymentId())
                .orderNo(entity.getOrderNo())
                .amount(String.valueOf(entity.getAmount()))
                .currency(entity.getCurrency())
                .status(entity.getStatus())
                .approvalUrl(entity.getApprovalUrl())
                .description(entity.getDescription())
                .build();

    }


    private PaymentDTO convertToDTO(Payment payment) {
        Transaction transaction = payment.getTransactions().getFirst();
        Amount amount = transaction.getAmount();

        return PaymentDTO.builder()
                .paymentId(payment.getId())
                .orderNo(transaction.getInvoiceNumber())
                .payerId(payment.getPayer().getPayerInfo().getPayerId())
                .amount(amount.getTotal())
                .currency(amount.getCurrency())
                .status(payment.getState())
                .description(transaction.getDescription())
                .build();
    }

    private PaymentEntity convertToEntity(Payment payment) {
        Transaction transaction = payment.getTransactions().getFirst();
        Amount amount = transaction.getAmount();

        return PaymentEntity.builder()
                .paymentId(payment.getId())
                .orderNo(transaction.getInvoiceNumber())
                .payerId(payment.getPayer().getPayerInfo().getPayerId())
                .amount(Double.valueOf(amount.getTotal()))
                .currency(amount.getCurrency())
                .status(payment.getState())
                .description(transaction.getDescription())
                .build();
    }
}
