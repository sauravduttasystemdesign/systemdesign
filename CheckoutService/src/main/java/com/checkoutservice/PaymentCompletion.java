package com.checkoutservice;

@RequiredArgsConstructor
public class PaymentCompletion {
    private final List<PaymentCompletionListener> paymentCompletionListeners= new ArrayList<>();
    void register(PaymentCompletionListener PaymentCompletionListener){
        paymentCompletionListeners.add(paymentCompletionListener);
    }
    void complete(PaymentDetails paymentDetails) {
        for (PaymentCompletionListener paymentCompletionListener : paymentCompletionListeners) {
            paymentCompletionListener.onPaymentCompletion(paymentDetails);
        }
    }
}