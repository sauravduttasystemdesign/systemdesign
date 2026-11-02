# Payment Processor

This example uses the **Strategy Pattern** to support UPI, credit card, and netbanking payments. Each method implements `PaymentStrategy`, and `PaymentProcessor` delegates payment to the selected strategy.

## How the classes work together

- `PaymentStrategy` defines `pay(double amount)`.
- `UpiPayment`, `CreditCardPayment`, and `NetbankingPayment` implement that contract.
- `PaymentFactory` selects a strategy by its type key: `UPI`, `CREDIT_CARD`, or `NET_BANKING`.
- `PaymentProcessor` asks the factory for the requested strategy and calls `pay(amount)`.
- `PaymentProcessorDemo` creates the strategy map and wires the factory and processor manually.

Example:

```java
PaymentProcessor paymentProcessor = new PaymentProcessor(paymentFactory);
paymentProcessor.processPayment("UPI", 499.00);
```

To add another payment method, implement `PaymentStrategy` and add it to the strategy map with a matching key.

## Project setup

The classes use Spring `@Component` / `@Service` annotations and Lombok `@RequiredArgsConstructor`. Add Spring and Lombok to the project's dependencies and enable Lombok annotation processing to compile this code. `Map.of` in the demo requires Java 9 or newer.

The demo manually wires its objects, so it does not start a Spring application context.
