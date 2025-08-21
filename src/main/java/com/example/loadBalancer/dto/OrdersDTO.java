package com.example.loadBalancer.dto;
import com.example.loadBalancer.enums.Priority;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class OrdersDTO {
    private String orderId;
    private Double latitude;
    private Double longitude;
    private String address;
    private Long packageWeight;
    private Priority priority;
}
