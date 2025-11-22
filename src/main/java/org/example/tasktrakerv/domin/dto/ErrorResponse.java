package org.example.tasktrakerv.domin.dto;

public record ErrorResponse(
        int statusCode,
        String message,
        String details
) {
}
