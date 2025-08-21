package com.example.loadBalancer.entity;

import com.example.loadBalancer.enums.Priority;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;



@Entity
@Getter
@Setter
public class Orders {
    @Id
    private String orderId;
    private Double latitude;
    private Double longitude;
    private String address;
    private Long packageWeight;
    private Priority priority;
}



