package com.example.loadBalancer.service;



import com.example.loadBalancer.ResouseNotFoundExceptoin.ResourceNotFoundException;
import com.example.loadBalancer.dto.OrdersDTO;
import com.example.loadBalancer.dto.VehiclesDTO;
import com.example.loadBalancer.entity.Orders;
import com.example.loadBalancer.entity.Vehicles;
import com.example.loadBalancer.repository.VehiclesRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Setter
@AllArgsConstructor
@Service
public class VehiclesService {

    private  final VehiclesRepository vehiclesRepository;
    private  final ModelMapper modelMapper;

    public void addAllVehicles(@Valid List<VehiclesDTO> vehiclesDTOS) {
        for(VehiclesDTO vehiclesDTO : vehiclesDTOS){
            Vehicles newVehicle = modelMapper.map(vehiclesDTO, Vehicles.class);
            vehiclesRepository.save(newVehicle);
        }
    }

    public List<Vehicles> getAllVehicles() {
        return vehiclesRepository.findAll();
    }
}
