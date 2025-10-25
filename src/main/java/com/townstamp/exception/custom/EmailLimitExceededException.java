package com.townstamp.exception.custom;

public class EmailLimitExceededException extends RuntimeException {
    public EmailLimitExceededException(String message) {
        super(message);
    }
}
