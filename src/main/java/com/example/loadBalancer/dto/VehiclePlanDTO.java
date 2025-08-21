package com.example.loadBalancer.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class VehiclePlanDTO {
    private String vehicleId;
    private double totalLoad;
    private String totalDistance;
    private List<OrdersDTO> assignedOrders;

    // Constructors, Getters, Setters
    public VehiclePlanDTO(String vehicleId, double totalLoad, String totalDistance, List<OrdersDTO> assignedOrders) {
        this.vehicleId = vehicleId;
        this.totalLoad = totalLoad;
        this.totalDistance = totalDistance;
        this.assignedOrders = assignedOrders;
    }

}
