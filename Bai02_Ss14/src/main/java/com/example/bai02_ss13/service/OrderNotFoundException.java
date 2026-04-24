package com.example.bai02_ss13.service;

public class OrderNotFoundException extends RuntimeException {
    public OrderNotFoundException(Long orderId) {
        super("Don hang khong ton tai: " + orderId);
    }
}

