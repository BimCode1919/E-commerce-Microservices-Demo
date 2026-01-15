package org.overcode250204.paymentservice.controllers;

import com.paypal.base.rest.PayPalRESTException;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.overcode250204.paymentservice.base.BaseResponse;
import org.overcode250204.paymentservice.dtos.PaymentDTO;
import org.overcode250204.paymentservice.services.PaypalService;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping("/paypal")
@RequiredArgsConstructor
public class PaymentController {
    private final PaypalService paypalService;

    @GetMapping("/pay")
    public BaseResponse<PaymentDTO> createPayment(@RequestParam String orderNo) throws Exception {
        PaymentDTO payment = paypalService.getPayment(orderNo);
        if (payment == null || payment.getApprovalUrl() == null) {
            return new BaseResponse<>(404, "Payment link not found for orderNo: " + orderNo, null);
        }
        return new BaseResponse<>(200, "Payment link retrieved successfully", payment);
    }

    @GetMapping("/success")
    public void success(@RequestParam("paymentId") String paymentId,
                        @RequestParam("PayerID") String payerId,
                        HttpServletResponse response) throws IOException {
        paypalService.handleSuccess(paymentId, payerId);
        response.sendRedirect("http://localhost:5173/user/orders");
    }

    @GetMapping("/cancel")
    public void cancel(@RequestParam("orderNo") String orderNo, HttpServletResponse response) throws IOException {
        paypalService.handleCancel(orderNo);
        response.sendRedirect("http://localhost:5173/user/orders");
    }
}
