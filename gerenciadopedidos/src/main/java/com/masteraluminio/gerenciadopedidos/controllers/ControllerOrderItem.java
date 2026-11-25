package com.masteraluminio.gerenciadopedidos.controllers;

import com.masteraluminio.gerenciadopedidos.model.OrderItem;
import com.masteraluminio.gerenciadopedidos.services.OrderService;
import com.masteraluminio.gerenciadopedidos.services.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orderitens")
public class ControllerOrderItem {

    private final OrderService orderService;

    public ControllerOrderItem(OrderService orderService, UserService userService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderItem> insert(){
        return null;
    }
}
