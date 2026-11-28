package com.checkoutservice;

@RequiredArgsConstructor
public class PaymentWorkflow {
    private final PaymentCompletion paymentCompletion;

    void processPayment(paymentDetails paymentDetails){
        paymentCompletion.complete(paymentDetails);
    }
}