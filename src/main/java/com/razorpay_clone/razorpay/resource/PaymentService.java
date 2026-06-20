package com.razorpay_clone.razorpay.resource;

import com.razorpay_clone.razorpay.dto.CreatePaymentInput;
import com.razorpay_clone.razorpay.dto.Payment;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


@Service
public class PaymentService
{
    private final List<Payment> payments = new ArrayList<>();

    public Payment getPayment(String id)
    {
        return payments.stream()
                .filter(payment -> payment.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Payment createPayment(CreatePaymentInput input)
    {
        Payment payment = new Payment(
                UUID.randomUUID().toString(),
                input.getCustomerName(),
                input.getAmount(),
                "CREATED"
        );

        payments.add(payment);
        return payment;
    }

    public List<Payment> getPayments()
    {
        return List.of(Payment.builder()
                .id("1")
                .customerName("John Doe")
                .amount(100.0)
                .status("CREATED")
                .build(),
                Payment.builder()
                        .id("2")
                        .customerName("Jane Smith")
                        .amount(200.0)
                        .status("COMPLETED")
                        .build());

    }
}
