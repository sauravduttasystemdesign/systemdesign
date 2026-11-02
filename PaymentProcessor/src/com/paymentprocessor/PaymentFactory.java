package com.paymentprocessor;

import java.util.Map;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PaymentFactory {
    private final Map<String,PaymentStrategy> ps;

    public PaymentStrategy getPaymentStrategy(String paymentType) {
        PaymentStrategy paymentStrategy = ps.get(paymentType);
        if (paymentStrategy == null) {
            throw new IllegalArgumentException("Unsupported Payment Strategy : "+paymentType);
        }
        return paymentStrategy;
    }
}
