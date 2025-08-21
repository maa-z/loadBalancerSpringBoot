package com.example.loadBalancer.service;


import com.example.loadBalancer.dto.OrdersDTO;
import com.example.loadBalancer.entity.Orders;
import com.example.loadBalancer.repository.OrdersRepository;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class OrdersService {

    private  final OrdersRepository ordersRepository;
    private  final ModelMapper modelMapper;

    public void addAllOrders(@Valid List<OrdersDTO> ordersDTos) {
        for(OrdersDTO orderDTO : ordersDTos){
            Orders newOrder = modelMapper.map(orderDTO, Orders.class);
            ordersRepository.save(newOrder);
        }

    }

    public List<Orders> getAllOrders() {
        return ordersRepository.findAll();
    }
}
