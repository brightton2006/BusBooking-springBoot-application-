package com.busbooking.services;

import com.busbooking.interfaces.Payment;
import com.busbooking.models.PaymentRecord;
import com.busbooking.repository.PaymentRepository;
import com.busbooking.threads.PaymentThread;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

/**
 * PaymentService - handles payment initiation and verification.
 * Supports Razorpay and Google Pay / UPI flow.
 */
@Service
public class PaymentService implements Payment {

    @Autowired
    private PaymentRepository paymentRepository;

    @Override
    public void pay(double amount) {
        System.out.println("Processing payment: " + amount);
        PaymentThread pt = new PaymentThread();
        pt.start();
        String paymentId = "PAY" + System.currentTimeMillis();
        PaymentRecord record = new PaymentRecord(paymentId, amount, "SUCCESS");
        paymentRepository.save(record);
    }

    /**
     * Initiate a Razorpay / Google Pay order.
     * Returns an order object that the frontend uses to launch the payment SDK.
     */
    public Map<String, Object> initiatePayment(double amount, String method, String bookingRef) {
        String orderId = "ORDER_" + System.currentTimeMillis();
        Map<String, Object> order = new HashMap<>();
        order.put("orderId",       orderId);
        order.put("amount",        (long)(amount * 100)); // paise
        order.put("currency",      "INR");
        order.put("method",        method);
        order.put("bookingRef",    bookingRef);
        order.put("keyId",         "rzp_test_BusBookingDemo"); // replace with real key
        return order;
    }

    /**
     * Verify and record a completed payment.
     */
    public Map<String, Object> verifyPayment(String razorpayPaymentId, String razorpayOrderId,
                                              String method, double amount, String bookingRef) {
        // In production: verify HMAC signature here
        PaymentThread pt = new PaymentThread();
        pt.start();

        String internalId = "PAY" + System.currentTimeMillis();
        String txnId      = razorpayPaymentId != null ? razorpayPaymentId
                                                      : "TXN" + System.currentTimeMillis();

        PaymentRecord record = new PaymentRecord(
            internalId, amount, "SUCCESS", method, bookingRef, txnId
        );
        paymentRepository.save(record);

        Map<String, Object> result = new HashMap<>();
        result.put("success",       true);
        result.put("paymentId",     internalId);
        result.put("transactionId", txnId);
        result.put("amount",        amount);
        result.put("method",        method);
        result.put("message",       "Payment successful!");
        return result;
    }

    public List<PaymentRecord> getAllPayments() {
        return paymentRepository.findAll();
    }
}
