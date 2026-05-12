package com.interview.paymentservice.api.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "PAYMENT_DB")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Payment{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer payementId;
    private String payementStatus;
    private String transactionId;
    private Integer orderId;
    private Double amount;
}