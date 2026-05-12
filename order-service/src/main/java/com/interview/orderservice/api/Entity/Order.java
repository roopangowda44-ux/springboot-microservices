package com.interview.orderservice.api.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ORDER_TB1")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private int qty;
    private double price;

}
