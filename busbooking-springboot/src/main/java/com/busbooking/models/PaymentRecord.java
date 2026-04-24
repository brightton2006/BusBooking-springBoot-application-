package com.busbooking.models;

import jakarta.persistence.*;

/**
 * Payment entity - stores payment details with method and booking reference.
 */
@Entity
@Table(name = "payments")
public class PaymentRecord {

    @Id
    @Column(nullable = false, unique = true)
    private String paymentId;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private String status;

    @Column
    private String paymentMethod; // RAZORPAY, GOOGLE_PAY, UPI

    @Column
    private String bookingReference;

    @Column
    private String transactionId;

    // JPA no-arg constructor
    public PaymentRecord() {}

    public PaymentRecord(String paymentId, double amount, String status) {
        this.paymentId = paymentId;
        this.amount    = amount;
        this.status    = status;
    }

    public PaymentRecord(String paymentId, double amount, String status,
                         String paymentMethod, String bookingReference, String transactionId) {
        this.paymentId        = paymentId;
        this.amount           = amount;
        this.status           = status;
        this.paymentMethod    = paymentMethod;
        this.bookingReference = bookingReference;
        this.transactionId    = transactionId;
    }

    public String getPaymentId()        { return paymentId; }
    public double getAmount()           { return amount; }
    public String getStatus()           { return status; }
    public String getPaymentMethod()    { return paymentMethod; }
    public String getBookingReference() { return bookingReference; }
    public String getTransactionId()    { return transactionId; }

    public void setPaymentId(String paymentId)               { this.paymentId = paymentId; }
    public void setAmount(double amount)                     { this.amount = amount; }
    public void setStatus(String status)                     { this.status = status; }
    public void setPaymentMethod(String paymentMethod)       { this.paymentMethod = paymentMethod; }
    public void setBookingReference(String bookingReference) { this.bookingReference = bookingReference; }
    public void setTransactionId(String transactionId)       { this.transactionId = transactionId; }
}
