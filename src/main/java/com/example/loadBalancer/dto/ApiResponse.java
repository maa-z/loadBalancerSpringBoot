package com.example.loadBalancer.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
public class ApiResponse {
    private String message;
    private String status;

    public ApiResponse() {}

    public ApiResponse(String message, String status) {
        this.message = message;
        this.status = status;
    }

}
