package com.maansi.fakestore.exception;

import java.time.LocalDateTime;
import java.util.Map;

// Every error from this API has this shape. fieldErrors is filled only for validation errors.
public record ApiErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> fieldErrors
) {
}
