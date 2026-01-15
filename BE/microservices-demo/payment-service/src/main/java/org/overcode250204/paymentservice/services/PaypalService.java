package org.overcode250204.paymentservice.services;

import com.paypal.api.payments.Payment;
import com.paypal.base.rest.PayPalRESTException;
import org.overcode250204.paymentservice.dtos.PaymentDTO;

public interface PaypalService {

    PaymentDTO createPayment(PaymentDTO req) throws Exception;

    Payment executePayment(String paymentId, String payerId) throws PayPalRESTException;

    PaymentDTO handleSuccess(String paymentId, String payerId);

    void handleCancel(String token);

    PaymentDTO getPayment(String token);
}
