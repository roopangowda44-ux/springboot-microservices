package com.interview.orderservice.api.common;

import com.interview.orderservice.api.Entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionResponse {

    private Order order;
    private Double amount;
    private String TransactionId;
    private String message;
}
