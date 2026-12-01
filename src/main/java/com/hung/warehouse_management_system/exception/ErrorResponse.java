package com.hung.warehouse_management_system.exception;

public record ErrorResponse(
        String timestamp,
        int status,
        String error,
        String message
){}
