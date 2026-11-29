package com.parkinglot.service.impl;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

import com.parkinglot.enums.PaymentType;
import com.parkinglot.model.ParkingTicket;
import com.parkinglot.service.PaymentMethod;
import com.parkinglot.service.PaymentService;

public final class PaymentServiceImpl implements PaymentService {
    private final Map<PaymentType, PaymentMethod> paymentMethods;

    public PaymentServiceImpl(Map<PaymentType, PaymentMethod> paymentMethods) {
        Objects.requireNonNull(paymentMethods, "paymentMethods must not be null");
        EnumMap<PaymentType, PaymentMethod> copy = new EnumMap<>(PaymentType.class);
        copy.putAll(paymentMethods);
        this.paymentMethods = Collections.unmodifiableMap(copy);
    }

    @Override
    public boolean processPayment(ParkingTicket parkingTicket, double amount, PaymentType paymentType) {
        Objects.requireNonNull(parkingTicket, "parkingTicket must not be null");
        Objects.requireNonNull(paymentType, "paymentType must not be null");
        if (!Double.isFinite(amount) || amount < 0) {
            throw new IllegalArgumentException("Payment amount must be a finite non-negative value");
        }
        PaymentMethod paymentMethod = paymentMethods.get(paymentType);
        if (paymentMethod == null) {
            throw new IllegalArgumentException("No payment method configured for " + paymentType);
        }
        return paymentMethod.pay(parkingTicket, amount);
    }
}
