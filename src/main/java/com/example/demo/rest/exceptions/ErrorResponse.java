package com.example.demo.rest.exceptions;

import java.time.Instant;

public record ErrorResponse(
        Instant timeStamp,
        int httpStatusCode,
        String error,
        String errorMessage
) {
}
