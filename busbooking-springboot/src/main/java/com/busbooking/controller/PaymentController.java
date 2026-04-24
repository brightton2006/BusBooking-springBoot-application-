package com.busbooking.controller;

import com.busbooking.models.PaymentRecord;
import com.busbooking.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * PaymentController - REST endpoints for online payment flow.
 * Supports Razorpay and Google Pay / UPI integration.
 */
@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    /**
     * GET /api/payments
     * Admin: View all payment records.
     */
    @GetMapping
    public ResponseEntity<List<PaymentRecord>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    /**
     * POST /api/payments/initiate
     * Create a payment order before launching the payment SDK.
     * Body: { "amount": 1500, "method": "RAZORPAY", "bookingRef": "B123..." }
     */
    @PostMapping("/initiate")
    public ResponseEntity<Map<String, Object>> initiatePayment(@RequestBody Map<String, Object> body) {
        double amount    = Double.parseDouble(body.get("amount").toString());
        String method    = (String) body.getOrDefault("method", "RAZORPAY");
        String bookingRef = (String) body.getOrDefault("bookingRef", "");
        return ResponseEntity.ok(paymentService.initiatePayment(amount, method, bookingRef));
    }

    /**
     * POST /api/payments/verify
     * Record a completed payment after SDK callback.
     * Body: { "razorpayPaymentId": "pay_xxx", "razorpayOrderId": "order_xxx",
     *         "method": "RAZORPAY", "amount": 1500, "bookingRef": "B123..." }
     */
    @PostMapping("/verify")
    public ResponseEntity<Map<String, Object>> verifyPayment(@RequestBody Map<String, Object> body) {
        String razorpayPaymentId = (String) body.getOrDefault("razorpayPaymentId", null);
        String razorpayOrderId   = (String) body.getOrDefault("razorpayOrderId", null);
        String method            = (String) body.getOrDefault("method", "RAZORPAY");
        double amount            = Double.parseDouble(body.get("amount").toString());
        String bookingRef        = (String) body.getOrDefault("bookingRef", "");

        return ResponseEntity.ok(
            paymentService.verifyPayment(razorpayPaymentId, razorpayOrderId, method, amount, bookingRef)
        );
    }
}
