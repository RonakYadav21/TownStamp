package com.townstamp.exception;

import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;
import com.townstamp.exception.custom.*;
import com.townstamp.exception.custom.BadRequestException;
import com.townstamp.exception.custom.ConflictException;
import com.townstamp.exception.custom.CustomException;
import com.townstamp.exception.custom.EmailLimitExceededException;
import com.townstamp.exception.custom.InternalServerErrorException;
import com.townstamp.exception.custom.InvalidTokenException;
import com.townstamp.exception.custom.NotFoundException;
import com.townstamp.exception.custom.ResourceNotFoundException;
import com.townstamp.exception.custom.TokenExpiredException;
import com.townstamp.exception.custom.UnauthorizedException;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    /** 🔹 Handle CustomException */
    @ExceptionHandler(CustomException.class)
    public ResponseEntity<UnifiedApiResponse> handleCustomException(CustomException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }
    @ExceptionHandler(PaymentProcessingException.class)
    public ResponseEntity<UnifiedApiResponse> handlePaymentProcessingException(PaymentProcessingException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    /** 🔹 Handle Validation Errors */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<UnifiedApiResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        String combinedErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return buildResponse(HttpStatus.BAD_REQUEST, combinedErrors);
    }

    /** 🔹 Handle Constraint Violations */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<UnifiedApiResponse> handleConstraintViolation(ConstraintViolationException ex) {
        List<String> errors = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                .collect(Collectors.toList());
        String message = String.join(", ", errors);
        return buildResponse(HttpStatus.BAD_REQUEST, message);
    }

    /** 🔹 Handle Unauthorized Access */
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<UnifiedApiResponse> handleUnauthorizedException(UnauthorizedException ex) {
        return buildResponse(HttpStatus.UNAUTHORIZED, ex.getMessage());
    }

    /** 🔹 Handle Resource Not Found */
    @ExceptionHandler({NoSuchElementException.class, ResourceNotFoundException.class, NotFoundException.class})
    public ResponseEntity<UnifiedApiResponse> handleNotFoundExceptions(RuntimeException ex) {
        return buildResponse(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    /** 🔹 Handle Bad Request */
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<UnifiedApiResponse> handleBadRequestException(BadRequestException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    /** 🔹 Handle Conflict */
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<UnifiedApiResponse> handleConflictException(ConflictException ex) {
        return buildResponse(HttpStatus.CONFLICT, ex.getMessage());
    }

    /** 🔹 Handle Token Exceptions */
    @ExceptionHandler({InvalidTokenException.class, TokenExpiredException.class})
    public ResponseEntity<UnifiedApiResponse> handleTokenExceptions(RuntimeException ex) {
        return buildResponse(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    /** 🔹 Handle Too Many Requests */
    @ExceptionHandler(EmailLimitExceededException.class)
    public ResponseEntity<UnifiedApiResponse> handleEmailLimitExceededException(EmailLimitExceededException ex) {
        return buildResponse(HttpStatus.TOO_MANY_REQUESTS, ex.getMessage());
    }

    /** 🔹 Handle Internal Server Error */
    @ExceptionHandler({InternalServerErrorException.class, Exception.class})
    public ResponseEntity<UnifiedApiResponse> handleGeneralException(Exception ex) {
        log.error("Unexpected error occurred", ex);
        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error: " + ex.getMessage());
    }

    /** ✅ Unified Response Builder */
    private ResponseEntity<UnifiedApiResponse> buildResponse(HttpStatus status, String message) {
        ErrorResponse error = new ErrorResponse()
                .error(message)
                .httpResponse(status.name())
                .responseCode(status.value());

        UnifiedApiResponse response = new UnifiedApiResponse()
                .meta(error)
                .data(null);

        return ResponseEntity.status(status).body(response);
    }
}
