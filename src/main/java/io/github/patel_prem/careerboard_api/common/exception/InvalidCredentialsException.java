package io.github.patel_prem.careerboard_api.common.exception;

public class InvalidCredentialsException extends RuntimeException {

    // One fixed message, so "wrong email" and "wrong password" are indistinguishable
    public InvalidCredentialsException() {
        super("Invalid email or password");
    }
}