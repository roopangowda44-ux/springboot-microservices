package com.interview.orderservice.api.service;

import com.interview.orderservice.api.Entity.Order;
import com.interview.orderservice.api.Repository.OrderRepository;
import com.interview.orderservice.api.common.Payment;
import com.interview.orderservice.api.common.TransactionRequest;
import com.interview.orderservice.api.common.TransactionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

@Service
@RefreshScope
public class OrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    @Lazy
    private RestTemplate restTemplate;

    @Value("${microservice.payment-service.endpoints.endpoint.uri}")
    private String ENDPOINT_URL;

    @Transactional
    public TransactionResponse saveOrder(TransactionRequest request) {

        String response = "";

        // Get order
        Order order = request.getOrder();

        // SAVE ORDER FIRST
        Order savedOrder = orderRepository.save(order);

        // Get payment
        Payment payment = request.getPayment();

        // NOW order id exists
        payment.setOrderId(savedOrder.getId());

        payment.setAmount(savedOrder.getPrice());

        // Call payment service
        Payment paymentResponse = restTemplate.postForObject(
                ENDPOINT_URL,
                payment,
                Payment.class
        );

        response = paymentResponse.getPayementStatus().equalsIgnoreCase("success")
                ? "Payment processing successful"
                : "Payment failed";

        return new TransactionResponse(
                savedOrder,
                paymentResponse.getAmount(),
                paymentResponse.getTransactionId(),
                response
        );
    }
}
