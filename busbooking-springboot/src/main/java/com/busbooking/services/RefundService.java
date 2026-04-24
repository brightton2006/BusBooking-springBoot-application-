package com.busbooking.services;

import org.springframework.stereotype.Service;

/**
 * RefundService - preserved from original RefundService.java.
 */
@Service
public class RefundService {

    public void refund(double amount) {
        System.out.println("Refund of " + amount + " initiated.");
    }
}
