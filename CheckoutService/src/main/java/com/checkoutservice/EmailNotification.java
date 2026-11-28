package com.checkoutservice;

@Component
public class EmailNotification implements PaymentCompletionListener {

    @Override
    void onPaymentCompletion(PaymentDetails paymentDetails){
        System.out.println("Email Notification sent");
    }
}