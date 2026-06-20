package com.razorpay_clone.razorpay.graphql.query;

import com.razorpay_clone.razorpay.dto.Payment;
import com.razorpay_clone.razorpay.resource.PaymentService;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller
public class PaymentQuery
{
    private final PaymentService paymentService;


    public PaymentQuery(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }

    @QueryMapping("payments")
    public List<Payment> payments()
    {
        return paymentService.getPayments();
    }

    @QueryMapping
    public Payment getPayment(String id)
    {
        return paymentService.getPayment(id);
    }
}
