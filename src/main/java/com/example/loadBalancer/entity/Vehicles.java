package com.example.loadBalancer.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Vehicles {
    @Id
    private String vehicleId;
    private Long capacity;
    private Double currentLatitude;
    private Double currentLongitude;
    private String currentAddress;
}
