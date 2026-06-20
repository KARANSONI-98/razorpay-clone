package com.razorpay_clone.razorpay.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Payment
{
    private String id;
    private String customerName;
    private Double amount;
    private String status;
}
