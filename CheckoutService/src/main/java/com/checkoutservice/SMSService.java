package com.checkoutservice;

@Component
public class SMSService implements PaymentCompletionListener {

    @Override
    void onPaymentCompletion(PaymentDetails paymentDetails){
        System.out.println("SMS Notification sent");
    }
}