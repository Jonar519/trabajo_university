package com.university.notifications.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public class ApiErrorResponse {

    private final String message;
    private final List<String> details;
    private final LocalDateTime timestamp;

    public ApiErrorResponse(String message, List<String> details, LocalDateTime timestamp) {
        this.message = message;
        this.details = details;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public List<String> getDetails() {
        return details;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
