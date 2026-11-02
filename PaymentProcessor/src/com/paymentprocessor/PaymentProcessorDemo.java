package com.paymentprocessor;

public final class PaymentProcessorDemo {
    private PaymentProcessorDemo() {}

    public static void main(String[] args) {
        PaymentProcessor upiProcessor = new PaymentProcessor(new UpiPayment());
        upiProcessor.processPayment(499.00);

        PaymentProcessor cardProcessor = new PaymentProcessor(new CreditCardPayment());
        cardProcessor.processPayment(1299.50);

        PaymentProcessor netbankingProcessor = new PaymentProcessor(new NetbankingPayment());
        netbankingProcessor.processPayment(2500.00);
    }
}
