package com.example.jpaCascadingDemoApplication.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.jpaCascadingDemoApplication.Model.Order;
import com.example.jpaCascadingDemoApplication.Model.OrderItem;
import com.example.jpaCascadingDemoApplication.Repository.OrderRepository;

@Service
public class OrderService {
    private final OrderRepository orderRepository;

    public OrderService(
        OrderRepository orderRepository
    ){
        this.orderRepository = orderRepository;
    }

    public Order createOrder(Order reqOrder){
        for (OrderItem item : reqOrder.getItems()) {
            item.setOrder(reqOrder);
        }
        return orderRepository.save(reqOrder);
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public void deleteOrder(Long id){
        Order order = orderRepository.findById(id)
            .orElseThrow(
                () -> new RuntimeException("Order not found!")
            );
        orderRepository.delete(order);
    }
}
