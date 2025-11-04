package com.example.upskilling.order_service.controller;

import com.example.upskilling.order_service.dto.OrderRequest;
import com.example.upskilling.order_service.service.OrderService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.spring6.fallback.FallbackMethod;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/order")
@Slf4j
public class Orderscontroller {
    @Autowired
    private OrderService orderService;

    @PostMapping("/create-orders")
    @CircuitBreaker(name="backendA", fallbackMethod = "fallbackmethod")
    public ResponseEntity<String> createOrders(@RequestBody OrderRequest orderRequest){
            orderService.placeOrder(orderRequest);
//            return ResponseEntity.ok("Orders Placed successfully");
            return ResponseEntity.status(HttpStatus.CREATED).body("Orders placed successfully");


    }

    @GetMapping("/hii")
    public String sample(){
        log.info("started");
        return "hii";

    }

    public ResponseEntity<String> fallbackmethod(OrderRequest orderRequest, Throwable throwable) {
        return ResponseEntity.status(HttpStatus.CREATED).body("something went wrong,please try again later");
    }
}
