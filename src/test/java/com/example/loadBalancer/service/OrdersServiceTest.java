package com.example.loadBalancer.service;

import com.example.loadBalancer.dto.OrdersDTO;
import com.example.loadBalancer.entity.Orders;
import com.example.loadBalancer.enums.Priority;
import com.example.loadBalancer.repository.OrdersRepository;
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

class OrdersServiceTest {

    @Mock
    private OrdersRepository ordersRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private OrdersService ordersService;

    public OrdersServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testAddAllOrders() {
        OrdersDTO dto = new OrdersDTO("ORD001", 12.9716, 77.5946, "MG Road, Bangalore", 10L, Priority.HIGH);

        Orders order = new Orders();
        order.setOrderId("ORD001");
        order.setPackageWeight(10L);
        order.setPriority(Priority.HIGH);

        // Mock modelMapper behavior
        when(modelMapper.map(dto, Orders.class)).thenReturn(order);

        // Call service
        ordersService.addAllOrders(List.of(dto));

        // Verify save was called
        verify(ordersRepository, times(1)).save(any(Orders.class));
    }

    @Test
    void testGetAllOrders() {
        Orders order = new Orders();
        order.setOrderId("ORD001");
        order.setPackageWeight(10L);
        order.setPriority(Priority.HIGH);

        when(ordersRepository.findAll()).thenReturn(Collections.singletonList(order));

        List<Orders> result = ordersService.getAllOrders();

        assertEquals(1, result.size());
        assertEquals("ORD001", result.get(0).getOrderId());
    }
}
