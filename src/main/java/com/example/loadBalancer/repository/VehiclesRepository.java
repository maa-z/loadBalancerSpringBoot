package com.example.loadBalancer.repository;


import com.example.loadBalancer.entity.Vehicles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface VehiclesRepository extends JpaRepository<Vehicles,String> {
}
