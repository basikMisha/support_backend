package org.example.support.dto.error;

import java.util.Map;

public record ErrorResponse(
        String message,
        Map<String, String> fieldErrors
) {
}
