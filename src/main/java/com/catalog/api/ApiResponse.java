package com.catalog.api;

import java.util.List;

/** Wire shape follows the existing platform response without importing its modules. */
public record ApiResponse<T>(String status, int statusCode, List<Message> message, T data) {
    public record Message(String type, String code, String message) {}

    public static <T> ApiResponse<T> error(int status, String message) {
        return new ApiResponse<>("ERROR", status, List.of(new Message("ERROR", null, message)), null);
    }
}
