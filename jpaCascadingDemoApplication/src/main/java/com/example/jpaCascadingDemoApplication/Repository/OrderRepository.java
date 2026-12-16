package com.example.jpaCascadingDemoApplication.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.jpaCascadingDemoApplication.Model.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{
    
}
