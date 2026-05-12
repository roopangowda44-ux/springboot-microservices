package com.interview.orderservice.api.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment{

    private Integer payementId;
    private String payementStatus;
    private String transactionId;
    private Integer orderId;
    private Double amount;
}
