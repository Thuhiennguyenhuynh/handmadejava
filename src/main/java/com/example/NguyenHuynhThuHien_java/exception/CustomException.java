package com.example.NguyenHuynhThuHien_java.exception;

public class CustomException extends RuntimeException {
    private int statusCode;

    public CustomException(String message) {
        super(message);
        this.statusCode = 400; // default là Bad Request
    }

    public CustomException(String message, int statusCode) {
        super(message);
        this.statusCode = statusCode;
    }

    public int getStatusCode() {
        return statusCode;
    }
}
