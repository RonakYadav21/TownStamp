package com.townstamp.util;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.razorpay.*;
import com.townstamp.entityDTO.RazorpayWebhookPayload;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class RazorpayUtil {

    @Value("${razorpay.key}")
    private String key;

    @Value("${razorpay.secret}")
    private String secret;

    public RazorpayClient getClient() throws RazorpayException {
        return new RazorpayClient(key, secret);
    }

    private static final ObjectMapper mapper = new ObjectMapper();

    public Order createOrder(Double amount, String receiptId) throws RazorpayException {
        RazorpayClient client = getClient();
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount * 100); // Convert to paise
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", receiptId);
        orderRequest.put("payment_capture", 1);
        return client.orders.create(orderRequest);
    }

    public boolean verifySignature(String orderId, String paymentId, String signature) {
        try {
            String data = orderId + "|" + paymentId;
            return Utils.verifySignature(data, signature, secret);
        } catch (RazorpayException e) {
            return false;
        }
    }

    /** verify webhook */
    public boolean verifyWebhookSignature(String payload, String signature) {
        try {
            Utils.verifyWebhookSignature(payload, signature, secret);
            return true;
        } catch (RazorpayException e) {
            return false;
        }
    }


    public static String extractOrderId(RazorpayWebhookPayload payload) throws Exception {
        JsonNode root = mapper.readTree(payload.getPayload());
        return root.path("payment").path("entity").path("order_id").asText();
    }

    public static String extractPaymentId(RazorpayWebhookPayload payload) throws Exception {
        JsonNode root = mapper.readTree(payload.getPayload());
        return root.path("payment").path("entity").path("id").asText();
    }
}

