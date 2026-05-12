package com.interview.paymentservice.api.service;

import com.interview.paymentservice.api.Entity.Payment;
import com.interview.paymentservice.api.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Random;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Transactional
    public Payment doPayment(Payment payment) {
        payment.setPayementStatus(PaymentProcessing());
        payment.setTransactionId(UUID.randomUUID().toString());
        return paymentRepository.save(payment);
    }

    public String PaymentProcessing(){
        //api should be 3rd party paymnet gateway
        return new Random().nextBoolean()?"Success":"false";
    }

    public Payment paymenthistoryByOrderId(int orderId) {  return paymentRepository.findByOrderId(orderId);
    }
}
