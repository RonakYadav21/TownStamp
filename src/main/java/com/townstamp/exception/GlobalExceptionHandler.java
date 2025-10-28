package com.townstamp.exception;

import com.townstamp.exception.custom.*;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import com.townstamp.entityDTO.ErrorResponse;
import com.townstamp.entityDTO.UnifiedApiResponse;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Slf4j
@ControllerAdvice
//@ControllerAdvice(assignableTypes = {ManufacturerApiDelegateImpl.class, CategoryApiDelegateImpl.class})
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<UnifiedApiResponse> handleCustomException(CustomException ex) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(ex.getMessage());
        errorResponse.setResponseCode(HttpStatus.BAD_REQUEST.value());

        UnifiedApiResponse unifiedApiResponse = new UnifiedApiResponse();
        unifiedApiResponse.setMeta(errorResponse);
        unifiedApiResponse.setData(null);

        return new ResponseEntity<>(unifiedApiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<UnifiedApiResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {

        String combinedErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(", "));

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(combinedErrors);
        errorResponse.setResponseCode(HttpStatus.BAD_REQUEST.value());

        UnifiedApiResponse unifiedApiResponse = new UnifiedApiResponse();
        unifiedApiResponse.setMeta(errorResponse);
        unifiedApiResponse.setData(ex.getBindingResult().getTarget());
        return new ResponseEntity<>(unifiedApiResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<UnifiedApiResponse> handleUnauthorizedException(UnauthorizedException ex) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(ex.getMessage());
        errorResponse.setResponseCode(HttpStatus.UNAUTHORIZED.value());

        UnifiedApiResponse unifiedApiResponse = new UnifiedApiResponse();
        unifiedApiResponse.setMeta(errorResponse);
        unifiedApiResponse.setData(null); // Optional: could return user or request info if available

        return new ResponseEntity<>(unifiedApiResponse, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            ConstraintViolationException ex) {

        List<String> errors = ex.getConstraintViolations().stream()
                .map(v -> {
                    // Extract field name and message
                    String path = v.getPropertyPath().toString();
                    String field = path.substring(path.lastIndexOf('.') + 1);
                    return field + ": " + v.getMessage();
                })
                .collect(Collectors.toList());

        ErrorResponse response = new ErrorResponse();
           response.setResponseCode(HttpStatus.BAD_REQUEST.value());
           response.setHttpResponse(HttpStatus.BAD_REQUEST);
           response.setError("Validation Requied !!! Field can't be null");


        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<UnifiedApiResponse> handleNoSuchElementException(NoSuchElementException ex) {

        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(ex.getMessage());
        errorResponse.setResponseCode(HttpStatus.NOT_FOUND.value());

        UnifiedApiResponse unifiedApiResponse = new UnifiedApiResponse();
        unifiedApiResponse.setMeta(errorResponse);
        unifiedApiResponse.setData(null);

        return new ResponseEntity<>(unifiedApiResponse, HttpStatus.NOT_FOUND);
    }

//   ===========Custom Exceptions=======

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<UnifiedApiResponse> handleBadRequestException(BadRequestException ex) {
        log.warn("BadRequestException: {}", ex.getMessage(), ex);
        return badRequest(ex.getMessage());
    }

    @ExceptionHandler(EmailLimitExceededException.class)
    public ResponseEntity<UnifiedApiResponse> handleEmailLimitExceededException(EmailLimitExceededException ex) {
        log.warn("EmailLimitExceededException: {}", ex.getMessage(), ex);
        return tooManyRequests(ex.getMessage());
    }


    @ExceptionHandler({InvalidTokenException.class, TokenExpiredException.class})
    public ResponseEntity<UnifiedApiResponse> handleTokenExceptions(RuntimeException ex) {
        log.warn("Token validation error: {}", ex.getMessage(), ex);
        return badRequest(ex.getMessage());
    }

    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<UnifiedApiResponse> handleConflictException(ConflictException ex) {
        log.warn("ConflictException: {}", ex.getMessage(), ex);
        return conflict(ex.getMessage());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<UnifiedApiResponse> handleNotFoundException(NotFoundException ex) {
        log.warn("NotFoundException: {}", ex.getMessage());
        return notFound(ex.getMessage());
    }

    @ExceptionHandler(InternalServerErrorException.class)
    public ResponseEntity<UnifiedApiResponse> handleInternalServerErrorException(InternalServerErrorException ex) {
        log.error("InternalServerErrorException: {}", ex.getMessage(), ex);
        return internalServerError(ex.getMessage());
    }

    // Handle all the General Exception methods
    @ExceptionHandler(Exception.class)
    public ResponseEntity<UnifiedApiResponse> handleGeneralException(Exception ex) {
        log.error("InternalServerErrorException: {}", ex.getMessage(), ex);
        return internalServerError("Internal Server Error:"+ex.getMessage());
    }

    @ExceptionHandler(InvalidInputException.class)
    public ResponseEntity<UnifiedApiResponse> handleInvalidInputException(InvalidInputException ex) {
        ErrorResponse errorResponse = new ErrorResponse();
        errorResponse.setError(ex.getMessage());
        errorResponse.setResponseCode(HttpStatus.BAD_REQUEST.value());

        UnifiedApiResponse unifiedApiResponse = new UnifiedApiResponse();
        unifiedApiResponse.setMeta(errorResponse);
        unifiedApiResponse.setData(null);

        return new ResponseEntity<>(unifiedApiResponse, HttpStatus.BAD_REQUEST);

    }

    // Helper methods for error responses
    private ResponseEntity<UnifiedApiResponse> badRequest(String message) {
        return ResponseEntity.badRequest().body(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse().error(message).responseCode(HttpStatus.BAD_REQUEST.value())));
    }

    private ResponseEntity<UnifiedApiResponse> tooManyRequests(String message) {
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse()
                                .error(message)
                                .responseCode(HttpStatus.TOO_MANY_REQUESTS.value())));
    }

    private ResponseEntity<UnifiedApiResponse> conflict(String message) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse().error(message).responseCode(HttpStatus.CONFLICT.value())));
    }

    private ResponseEntity<UnifiedApiResponse> notFound(String message) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse().error(message).responseCode(HttpStatus.NOT_FOUND.value())));
    }

    private ResponseEntity<UnifiedApiResponse> internalServerError(String message) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new UnifiedApiResponse()
                        .meta(new ErrorResponse().error(message).responseCode(HttpStatus.INTERNAL_SERVER_ERROR.value())));
    }


}
