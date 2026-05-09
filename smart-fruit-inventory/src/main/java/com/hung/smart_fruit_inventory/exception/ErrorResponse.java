package com.hung.smart_fruit_inventory.exception;

public record ErrorResponse(
        String timestamp,
        int status,
        String error,
        String message
){}
