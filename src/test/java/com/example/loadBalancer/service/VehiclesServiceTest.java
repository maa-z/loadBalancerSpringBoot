package com.example.loadBalancer.service;

import com.example.loadBalancer.dto.VehiclesDTO;
import com.example.loadBalancer.entity.Vehicles;
import com.example.loadBalancer.repository.VehiclesRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class VehiclesServiceTest {

    @Mock
    private VehiclesRepository vehiclesRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private VehiclesService vehiclesService;

    public VehiclesServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddAllVehicles() {
        VehiclesDTO dto = new VehiclesDTO("VEH001", 100L, 12.9716, 77.6413, "Indiranagar");
        Vehicles vehicle = new Vehicles();
        vehicle.setVehicleId("VEH001");

        // Mock modelMapper behavior
        when(modelMapper.map(dto, Vehicles.class)).thenReturn(vehicle);

        // Call service
        vehiclesService.addAllVehicles(List.of(dto));

        // Verify repository.save() was called once
        verify(vehiclesRepository, times(1)).save(any(Vehicles.class));
    }

    @Test
    void testGetAllVehicles() {
        Vehicles vehicle = new Vehicles();
        vehicle.setVehicleId("VEH001");

        when(vehiclesRepository.findAll()).thenReturn(Collections.singletonList(vehicle));

        List<Vehicles> result = vehiclesService.getAllVehicles();

        assertEquals(1, result.size());
        assertEquals("VEH001", result.get(0).getVehicleId());
    }
}
