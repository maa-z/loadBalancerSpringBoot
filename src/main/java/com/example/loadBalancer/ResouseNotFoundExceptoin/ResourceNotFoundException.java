package com.example.loadBalancer.ResouseNotFoundExceptoin;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
