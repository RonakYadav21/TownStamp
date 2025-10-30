package com.townstamp.delegate;

import com.townstamp.APIs.Wallet.WalletApiDelegate;
import com.townstamp.entity.PaymentOrder;
import com.townstamp.entity.Signup;
import com.townstamp.entity.Wallet;
import com.townstamp.entityDTO.*;
import com.townstamp.repository.signupRepository;
import com.townstamp.service.PaymentWebhookService;
import com.townstamp.service.RazorpayService;
import com.townstamp.service.WalletService;
import com.townstamp.util.RazorpayUtil;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Service
public class WalletApiDelegateImpl implements WalletApiDelegate {
    private final RazorpayService razorpayService;
    private final WalletService walletService;
    private final signupRepository signupRepository;
    private final PaymentWebhookService webhookService;

    public WalletApiDelegateImpl(RazorpayService razorpayService, WalletService walletService, signupRepository signupRepository,PaymentWebhookService webhookService) {
        this.razorpayService = razorpayService;
        this.walletService = walletService;
        this.signupRepository = signupRepository;
        this.webhookService=webhookService;
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> createWalletOrder(String xTenantID, CreateOrderRequest createOrderRequest) {
        Signup user = signupRepository.findById(createOrderRequest.getUserId()).orElseThrow();
//        PaymentOrder order = razorpayService.createPaymentOrder(user, BigDecimal.valueOf(createOrderRequest.getAmount()));
        PaymentOrder order = razorpayService.createPaymentOrder(
                user,
                BigDecimal.valueOf(createOrderRequest.getAmount())  // ✅ FIXED
        );
        CreateWalletOrder200Response responseData  = new CreateWalletOrder200Response();
        responseData .setOrderId(order.getOrderId());
        responseData .setAmount(createOrderRequest.getAmount());
        responseData .setCurrency("INR");
        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.CREATED.name())
                        .responseCode(HttpStatus.CREATED.value()))
                .data(responseData);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> razorpayWebhook(String xRazorpaySignature, RazorpayWebhookPayload razorpayWebhookPayload) {
        try{
            String orderId = RazorpayUtil.extractOrderId(razorpayWebhookPayload);
            String paymentId = RazorpayUtil.extractPaymentId(razorpayWebhookPayload);

            webhookService.processSuccessfulPayment(orderId, paymentId, xRazorpaySignature);

            UnifiedApiResponse response = new UnifiedApiResponse()
                    .meta(new ErrorResponse()
                            .error(null)
                            .httpResponse(HttpStatus.OK.name())
                            .responseCode(HttpStatus.OK.value()))
                    .data(Map.of(
                            "status", "success",
                            "message", "Payment captured successfully",
                            "orderId", orderId,
                            "paymentId", paymentId
                    ));
            return ResponseEntity.ok(response);
        }catch (Exception ex) {
            UnifiedApiResponse errorResponse = new UnifiedApiResponse()
                    .meta(new ErrorResponse()
                            .error(ex.getMessage())
                            .httpResponse(HttpStatus.BAD_REQUEST.name())
                            .responseCode(HttpStatus.BAD_REQUEST.value()))
                    .data(null);

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
        }
    }

    @Override
    public ResponseEntity<UnifiedApiResponse> verifyWalletPayment(String xTenantID, VerifyPaymentRequest verifyPaymentRequest) {
        String orderId = verifyPaymentRequest.getOrderId();
        String paymentId = verifyPaymentRequest.getPaymentId();

        // mark Razorpay order as paid
        razorpayService.markOrderPaid(orderId);

        // credit wallet
        PaymentOrder order = razorpayService.getOrderByOrderId(orderId);
        Wallet wallet = walletService.getOrCreateWallet(order.getUser());
        walletService.creditWallet(wallet, order.getAmount(), paymentId, "Wallet Top-up");

        VerifyWalletPayment200Response responseData = new VerifyWalletPayment200Response();
        responseData.setMessage("Wallet credited successfully");

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(new ErrorResponse()
                        .error(null)
                        .httpResponse(HttpStatus.OK.name())
                        .responseCode(HttpStatus.OK.value()))
                .data(responseData);

        return ResponseEntity.ok(response);
    }

//    @Override
//    public ResponseEntity<RazorpayWebhook200Response> razorpayWebhook(String xRazorpaySignature, RazorpayWebhookPayload razorpayWebhookPayload) {
//        // parse body, extract order_id & payment_id according to event structure
//        // For example event: payment.captured -> payload.payment.entity => { "order_id": "order_xxx", "id": "pay_xxx" }
//        // Use your JSON parser (Jackson) to extract values
//        try {
//            // pseudo-parsing - replace with actual parsing
//            String orderId = extractOrderIdFromWebhook(razorpayWebhookPayload);
//            String paymentId = extractPaymentIdFromWebhook(razorpayWebhookPayload);
//
//            // verify signature using Razorpay SDK method (verify webhook)
//            // razorpayUtil.verifyWebhookSignature(body, signature) - implement in utility
//            webhookService.processSuccessfulPayment(orderId, paymentId, signature);
//
//            return ResponseEntity.ok(Map.of("status", "ok"));
//        } catch (Exception ex) {
//            return ResponseEntity.status(400).body(Map.of("error", ex.getMessage()));
//        }
//        return WalletApiDelegate.super.razorpayWebhook(xRazorpaySignature, razorpayWebhookPayload);
//    }

}
