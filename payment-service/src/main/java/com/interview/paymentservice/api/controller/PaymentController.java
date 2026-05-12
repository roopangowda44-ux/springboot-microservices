package com.interview.paymentservice.api.controller;

import com.interview.paymentservice.api.Entity.Payment;
import com.interview.paymentservice.api.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/doPayment")
    public Payment doPayment(@RequestBody Payment payment) {

        return paymentService.doPayment(payment);
    }

    @GetMapping("/{orderId}")
    public Payment paymenthistoryByOrderId(@PathVariable int orderId) {
        return paymentService.paymenthistoryByOrderId(orderId);
    }

}
