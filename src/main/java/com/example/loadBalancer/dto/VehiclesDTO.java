package com.example.loadBalancer.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class VehiclesDTO {
    private String vehicleId;
    private Long capacity;
    private Double currentLatitude;
    private Double currentLongitude;
    private String currentAddress;
}
