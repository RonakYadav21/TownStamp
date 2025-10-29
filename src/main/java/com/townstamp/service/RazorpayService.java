package com.townstamp.service;

import com.razorpay.*;
import com.townstamp.entity.*;
import com.townstamp.enums.*;
import com.townstamp.exception.custom.PaymentProcessingException;
import com.townstamp.repository.*;
import com.townstamp.util.RazorpayUtil;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class RazorpayService {

    private final RazorpayUtil razorpayUtil;
    private final PaymentOrderRepository paymentOrderRepo;

    public RazorpayService(RazorpayUtil razorpayUtil, PaymentOrderRepository paymentOrderRepo) {
        this.razorpayUtil = razorpayUtil;
        this.paymentOrderRepo = paymentOrderRepo;
    }

    public PaymentOrder createPaymentOrder(Signup user, BigDecimal amount){
        try{
            Order order = razorpayUtil.createOrder(amount.doubleValue(), "receipt_" + user.getId() + "_" + System.currentTimeMillis());
            PaymentOrder paymentOrder = new PaymentOrder();
            paymentOrder.setUser(user);
            paymentOrder.setOrderId(order.get("id"));
            paymentOrder.setAmount(amount);
            paymentOrder.setStatus(PaymentStatus.CREATED);
            paymentOrder.setPaymentMethod(PaymentMethod.RAZORPAY);
            return paymentOrderRepo.save(paymentOrder);
        }catch (RazorpayException e) {
            // Wrap it inside your custom runtime exception
            throw new PaymentProcessingException("Failed to create Razorpay order: " + e.getMessage(), e);
        }

    }

    public void markOrderPaid(String orderId) {
        PaymentOrder order = paymentOrderRepo.findByOrderId(orderId);
        if (order != null) {
            order.setStatus(PaymentStatus.PAID);
            order.setUpdatedAt(LocalDateTime.now());
            paymentOrderRepo.save(order);
        }
    }

    public PaymentOrder getOrderByOrderId(String orderId) {
        return paymentOrderRepo.findByOrderId(orderId);
    }
}

