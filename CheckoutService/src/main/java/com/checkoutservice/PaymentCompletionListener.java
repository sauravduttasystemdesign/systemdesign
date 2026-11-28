package com.checkoutservice;

public interface PaymentCompletionListener {

    void onPaymentCompletion(PaymentDetails paymentDetails);
}