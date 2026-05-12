package com.interview.paymentservice.api.Repository;

import com.interview.paymentservice.api.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, Integer> {


    Payment findByOrderId(int orderId);
}
