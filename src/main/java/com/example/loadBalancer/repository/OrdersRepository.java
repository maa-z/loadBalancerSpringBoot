package com.example.loadBalancer.repository;

import com.example.loadBalancer.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface OrdersRepository extends JpaRepository<Orders,String> {
}
