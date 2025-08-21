//package com.example.loadBalancer.controller;
//
//
//import com.example.loadBalancer.config.HaversineConfig;
//import com.example.loadBalancer.dto.ApiResponse;
//import com.example.loadBalancer.dto.VehiclesDTO;
//import com.example.loadBalancer.entity.Orders;
//import com.example.loadBalancer.entity.Vehicles;
//import com.example.loadBalancer.service.OrdersService;
//import com.example.loadBalancer.service.VehiclesService;
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//import org.modelmapper.ModelMapper;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import com.example.loadBalancer.dto.OrdersDTO;
//import com.example.loadBalancer.dto.VehiclePlanDTO;
//import com.example.loadBalancer.config.HaversineConfig;
//
//import java.util.ArrayList;
//import java.util.Comparator;
//import java.util.List;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/api/dispatch")
//public class DispatchController {
//
//    private  final OrdersService ordersService;
//    private final VehiclesService vehiclesService;
//    private  final ModelMapper modelMapper;
//    private final HaversineConfig haversineConfig;
//
//    @PostMapping("/orders")
//    public ResponseEntity<ApiResponse> takeAllOrders(@RequestBody @Valid List<OrdersDTO> ordersDTos){
//        ordersService.addAllOrders(ordersDTos);
//        return ResponseEntity.ok(new ApiResponse("Delivery orders accepted.", "success"));
//    }
//
//    @PostMapping("/vehicles")
//    public ResponseEntity<ApiResponse>  takeAllVehicles(@RequestBody @Valid List<VehiclesDTO> vehiclesDTOS){
//        vehiclesService.addAllVehicles(vehiclesDTOS);
//        return ResponseEntity.ok(new ApiResponse("Vehicle details accepted.", "success"));
//    }
//
//    @GetMapping("/plan")
//    public List<VehiclePlanDTO> getPlan(){
//        List<Orders> orders = ordersService.getAllOrders();
//        List<Vehicles> vehicles = vehiclesService.getAllVehicles();
//
//        orders.sort(Comparator.comparingInt(o -> {
//            switch (o.getPriority()) {
//                case HIGH: return 1;
//                case MEDIUM: return 2;
//                case LOW: return 3;
//                default: return 4;
//            }
//        }));
//
//        List<VehiclePlanDTO> plan = new ArrayList<>();
//
//        // Prepare plan objects for each vehicle
//        for (Vehicles v : vehicles) {
//            plan.add(new VehiclePlanDTO(
//                    v.getVehicleId(),
//                    0,
//                    "0 km",
//                    new ArrayList<>()
//            ));
//        }
//
//        // Assign orders one by one
//        for (Orders order : orders) {
//            VehiclePlanDTO bestVehicle = null;
//            double bestDistance = Double.MAX_VALUE;
//
//            for (int i = 0; i < vehicles.size(); i++) {
//                Vehicles vehicle = vehicles.get(i);
//                VehiclePlanDTO vehiclePlan = plan.get(i);
//
//                // Check capacity
//                if (vehiclePlan.getTotalLoad() + order.getPackageWeight() <= vehicle.getCapacity()) {
//                    // Calculate distance from vehicle current location to order
//                    double distance = haversineConfig.calculateHaversine(
//                            vehicle.getCurrentLatitude(),
//                            vehicle.getCurrentLongitude(),
//                            order.getLatitude(),
//                            order.getLongitude()
//                    );
//
//                    if (distance < bestDistance) {
//                        bestDistance = distance;
//                        bestVehicle = vehiclePlan;
//                    }
//                }
//            }
//
//            if (bestVehicle != null) {
//                // Map order to DTO
//                OrdersDTO orderDto = modelMapper.map(order, OrdersDTO.class);
//
//                // Add to vehicle plan
//                bestVehicle.getAssignedOrders().add(orderDto);
//
//                // Update total load
//                bestVehicle.setTotalLoad(bestVehicle.getTotalLoad() + order.getPackageWeight());
//
//                // Update total distance
//                double currentDistance = Double.parseDouble(bestVehicle.getTotalDistance().replace(" km", ""));
//                bestVehicle.setTotalDistance((currentDistance + bestDistance) + " km");
//            }
//        }
//
//        return plan;
//
//    }
//
//}



package com.example.loadBalancer.controller;

import com.example.loadBalancer.config.HaversineConfig;
import com.example.loadBalancer.dto.ApiResponse;
import com.example.loadBalancer.dto.VehiclesDTO;
import com.example.loadBalancer.entity.Orders;
import com.example.loadBalancer.entity.Vehicles;
import com.example.loadBalancer.service.OrdersService;
import com.example.loadBalancer.service.VehiclesService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.loadBalancer.dto.OrdersDTO;
import com.example.loadBalancer.dto.VehiclePlanDTO;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/dispatch")
public class DispatchController {

    private final OrdersService ordersService;
    private final VehiclesService vehiclesService;
    private final ModelMapper modelMapper;
    private final HaversineConfig haversineConfig;

    @PostMapping("/orders")
    public ResponseEntity<ApiResponse> takeAllOrders(@RequestBody @Valid List<OrdersDTO> ordersDTos) {
        try {
            ordersService.addAllOrders(ordersDTos);
            return ResponseEntity.ok(new ApiResponse("Delivery orders accepted.", "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Failed to save orders: " + e.getMessage(), "error"));
        }
    }

    @PostMapping("/vehicles")
    public ResponseEntity<ApiResponse> takeAllVehicles(@RequestBody @Valid List<VehiclesDTO> vehiclesDTOS) {
        try {
            vehiclesService.addAllVehicles(vehiclesDTOS);
            return ResponseEntity.ok(new ApiResponse("Vehicle details accepted.", "success"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Failed to save vehicles: " + e.getMessage(), "error"));
        }
    }

    @GetMapping("/plan")
    public ResponseEntity<?> getPlan() {
        try {
            List<Orders> orders = ordersService.getAllOrders();
            List<Vehicles> vehicles = vehiclesService.getAllVehicles();

            // Sort orders by priority
            orders.sort(Comparator.comparingInt(o -> {
                switch (o.getPriority()) {
                    case HIGH: return 1;
                    case MEDIUM: return 2;
                    case LOW: return 3;
                    default: return 4;
                }
            }));

            List<VehiclePlanDTO> plan = new ArrayList<>();

            // Prepare plan objects for each vehicle
            for (Vehicles v : vehicles) {
                plan.add(new VehiclePlanDTO(
                        v.getVehicleId(),
                        0,
                        "0 km",
                        new ArrayList<>()
                ));
            }

            // Assign orders one by one
            for (Orders order : orders) {
                VehiclePlanDTO bestVehicle = null;
                double bestDistance = Double.MAX_VALUE;

                for (int i = 0; i < vehicles.size(); i++) {
                    Vehicles vehicle = vehicles.get(i);
                    VehiclePlanDTO vehiclePlan = plan.get(i);

                    // Check capacity
                    if (vehiclePlan.getTotalLoad() + order.getPackageWeight() <= vehicle.getCapacity()) {
                        double distance = haversineConfig.calculateHaversine(
                                vehicle.getCurrentLatitude(),
                                vehicle.getCurrentLongitude(),
                                order.getLatitude(),
                                order.getLongitude()
                        );

                        if (distance < bestDistance) {
                            bestDistance = distance;
                            bestVehicle = vehiclePlan;
                        }
                    }
                }

                if (bestVehicle != null) {
                    OrdersDTO orderDto = modelMapper.map(order, OrdersDTO.class);
                    bestVehicle.getAssignedOrders().add(orderDto);
                    bestVehicle.setTotalLoad(bestVehicle.getTotalLoad() + order.getPackageWeight());

                    double currentDistance = Double.parseDouble(bestVehicle.getTotalDistance().replace(" km", ""));
                    bestVehicle.setTotalDistance((currentDistance + bestDistance) + " km");
                }
            }

            return ResponseEntity.ok(plan);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse("Failed to generate plan: " + e.getMessage(), "error"));
        }
    }
}
