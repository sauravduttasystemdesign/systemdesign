# Payment Processor — Strategy Pattern

`PaymentProcessor` delegates payment to an injected `PaymentStrategy`. Each payment method implements the same `pay(double amount)` contract, so callers can select UPI, credit card, or netbanking without changing the processor.

```java
PaymentProcessor processor = new PaymentProcessor(new UpiPayment());
processor.processPayment(499.00);
```

The example is under `src/com/paymentprocessor`. `PaymentProcessorDemo` shows all three strategies.

Run from this directory with a Java JDK:

```sh
mkdir -p out
javac -d out $(find src -name '*.java')
java -cp out com.paymentprocessor.PaymentProcessorDemo
```
