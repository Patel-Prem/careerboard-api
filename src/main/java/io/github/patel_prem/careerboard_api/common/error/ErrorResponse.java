package io.github.patel_prem.careerboard_api.common.error;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        Instant timestamp,
        int status,
        String error,
        String message,
        String path,
        List<FieldError> fieldErrors
) {

    public record FieldError(String field, String message) {
    }

    // Compact constructor: runs on every instance, normalizes fieldErrors
    public ErrorResponse {
        fieldErrors = (fieldErrors == null || fieldErrors.isEmpty())
                ? null
                : List.copyOf(fieldErrors);
    }

    // For 401, 403, 404, 409, 500 and so on
    public static ErrorResponse of(int status, String error, String message, String path) {
        return new ErrorResponse(now(), status, error, message, path, null);
    }

    // For 400 validation failures
    public static ErrorResponse ofValidation(String message, String path, List<FieldError> fieldErrors) {
        return new ErrorResponse(now(), 400, "Validation Failed", message, path, fieldErrors);
    }

    private static Instant now() {
        return Instant.now().truncatedTo(ChronoUnit.MILLIS);
    }
}