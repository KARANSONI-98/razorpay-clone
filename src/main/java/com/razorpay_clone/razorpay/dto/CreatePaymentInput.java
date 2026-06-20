package com.razorpay_clone.razorpay.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class CreatePaymentInput
{
    private String customerName;
    private Double amount;
}
