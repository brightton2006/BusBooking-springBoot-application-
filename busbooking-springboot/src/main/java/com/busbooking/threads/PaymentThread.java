package com.busbooking.threads;

/**
 * PaymentThread - preserved from original project.
 * Simulates async payment processing.
 */
public class PaymentThread extends Thread {

    @Override
    public void run() {
        System.out.println("Processing payment...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Payment Successful!");
    }
}
