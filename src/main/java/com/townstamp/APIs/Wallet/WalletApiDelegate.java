package com.townstamp.APIs.Wallet;

import com.townstamp.entityDTO.CreateOrderRequest;
import com.townstamp.entityDTO.RazorpayWebhookPayload;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.entityDTO.VerifyPaymentRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.multipart.MultipartFile;

import jakarta.validation.constraints.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import jakarta.annotation.Generated;

/**
 * A delegate to be called by the {@link WalletApiController}}.
 * Implement this interface with a {@link org.springframework.stereotype.Service} annotated class.
 */
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2025-11-01T14:05:36.668310100+05:30[Asia/Calcutta]", comments = "Generator version: 7.11.0")
public interface WalletApiDelegate {

    default Optional<NativeWebRequest> getRequest() {
        return Optional.empty();
    }

    /**
     * POST /wallet/create-order : Create Razorpay order for wallet top-up
     * Creates a Razorpay order for a user to top up their wallet balance.
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param createOrderRequest  (required)
     * @return Razorpay order created successfully (status code 201)
     *         or Invalid request payload (status code 400)
     *         or Razorpay server error (status code 500)
     * @see WalletApi#createWalletOrder
     */
    default ResponseEntity<UnifiedApiResponse> createWalletOrder(String xTenantID,
        CreateOrderRequest createOrderRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /wallet/razorpay-webhook : Razorpay Webhook for server-side payment capture
     * Razorpay posts events (e.g., &#x60;payment.captured&#x60;) to this endpoint. Used for backend verification and wallet crediting via server webhook. 
     *
     * @param xRazorpaySignature Signature sent by Razorpay for verifying webhook authenticity. (required)
     * @param razorpayWebhookPayload  (required)
     * @return Webhook processed successfully (status code 201)
     *         or Invalid webhook payload or signature verification failed (status code 400)
     *         or Server error while processing Razorpay webhook (status code 500)
     * @see WalletApi#razorpayWebhook
     */
    default ResponseEntity<UnifiedApiResponse> razorpayWebhook(String xRazorpaySignature,
        RazorpayWebhookPayload razorpayWebhookPayload) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

    /**
     * POST /wallet/verify-payment : Verify Razorpay payment and credit wallet
     * Verifies a successful Razorpay payment and credits the user’s wallet balance.
     *
     * @param xTenantID Tenant identifier for multi-tenancy. (required)
     * @param verifyPaymentRequest  (required)
     * @return Wallet credited successfully (status code 201)
     *         or Invalid payment verification payload (status code 400)
     *         or Server error while verifying payment (status code 500)
     * @see WalletApi#verifyWalletPayment
     */
    default ResponseEntity<UnifiedApiResponse> verifyWalletPayment(String xTenantID,
        VerifyPaymentRequest verifyPaymentRequest) {
        getRequest().ifPresent(request -> {
            for (MediaType mediaType: MediaType.parseMediaTypes(request.getHeader("Accept"))) {
                if (mediaType.isCompatibleWith(MediaType.valueOf("application/json"))) {
                    String exampleString = "{ \"data\" : { \"sampleField\" : \"sample data value\", \"description\" : \"This is an example of the data section.\" }, \"meta\" : { \"error\" : \"example of Error message for API\", \"httpResponse\" : \"exampleCode\", \"responseCode\" : 0 } }";
                    ApiUtil.setExampleResponse(request, "application/json", exampleString);
                    break;
                }
            }
        });
        return new ResponseEntity<>(HttpStatus.NOT_IMPLEMENTED);

    }

}
