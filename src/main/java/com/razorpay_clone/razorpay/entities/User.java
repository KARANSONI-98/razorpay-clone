package com.razorpay_clone.razorpay.entities;

import lombok.Builder;
import lombok.Data;

import java.util.Set;

@Data
@Builder
public class User
{
    private String Id;
    private String email;
    private String pass;
    private Set<String> roles;
}
