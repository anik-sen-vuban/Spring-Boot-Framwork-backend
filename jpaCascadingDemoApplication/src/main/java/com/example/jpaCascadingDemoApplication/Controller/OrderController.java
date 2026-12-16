package com.example.jpaCascadingDemoApplication.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.jpaCascadingDemoApplication.Model.Order;
import com.example.jpaCascadingDemoApplication.Service.OrderService;

import lombok.AllArgsConstructor;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@AllArgsConstructor
@RestController
@RequestMapping ("/api")
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/orders")
    public ResponseEntity<Order> createOrder(
        @RequestBody Order reqOrder
    ) {
        return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(orderService.createOrder(reqOrder));
    }

    @GetMapping("/orders")
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity
        .status(HttpStatus.OK)
        .body(orderService.getAllOrders());
    }
    
    @DeleteMapping("/orders/delete/{orderId}")
    public ResponseEntity<String> deleteAOrder(
        @PathVariable Long orderId
    ){
        orderService.deleteOrder(orderId);
        return ResponseEntity
        .status(HttpStatus.OK)
        .body("Successfully deleted");
    }
    
}
