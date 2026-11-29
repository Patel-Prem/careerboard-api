package io.github.patel_prem.careerboard_api.common.exception;

public class InvalidTokenException extends RuntimeException {

    // Deliberately vague: never reveal whether a token was expired, revoked, or fake
    public InvalidTokenException() {
        super("Invalid or expired token");
    }

    public InvalidTokenException(Throwable cause) {
        super("Invalid or expired token", cause);
    }
}