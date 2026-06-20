package com.razorpay_clone.razorpay.graphql.mutation;

import com.razorpay_clone.razorpay.dto.CreatePaymentInput;
import com.razorpay_clone.razorpay.dto.Payment;
import com.razorpay_clone.razorpay.resource.PaymentService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

@Controller
public class PaymentMutation
{
    private final PaymentService paymentService;


    public PaymentMutation(PaymentService paymentService)
    {
        this.paymentService = paymentService;
    }

    @MutationMapping
    public Payment createPayment(@Argument("input") CreatePaymentInput request)
    {
        return paymentService.createPayment(request);
    }
}
