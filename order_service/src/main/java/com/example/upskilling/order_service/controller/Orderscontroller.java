package com.example.upskilling.order_service.controller;

import com.example.upskilling.order_service.dto.OrderRequest;
import com.example.upskilling.order_service.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@Slf4j
public class Orderscontroller {
    @Autowired
    private OrderService orderService;

    @PostMapping("/create-orders")
    public ResponseEntity<String> createOrders(@RequestBody OrderRequest orderRequest){
        try{
            orderService.placeOrder(orderRequest);
//            return ResponseEntity.ok("Orders Placed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body("Orders placed successfully");

        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/hii")
    public String sample(){
        log.info("started");
        return "hii";

    }
}
