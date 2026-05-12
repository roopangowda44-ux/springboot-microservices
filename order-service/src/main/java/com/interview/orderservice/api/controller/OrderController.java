package com.interview.orderservice.api.controller;

import com.interview.orderservice.api.common.TransactionRequest;
import com.interview.orderservice.api.common.TransactionResponse;
import com.interview.orderservice.api.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    public OrderService orderService;

    @PostMapping("/bookOrder1")
    public TransactionResponse bookOrder(@RequestBody TransactionRequest request){

        return orderService.saveOrder(request);

    }
}
