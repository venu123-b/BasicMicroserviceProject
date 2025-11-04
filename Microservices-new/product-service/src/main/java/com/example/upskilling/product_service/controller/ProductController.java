package com.example.upskilling.product_service.controller;

import com.example.upskilling.product_service.dto.ProductRequest;
import com.example.upskilling.product_service.dto.ProductResponse;
import com.example.upskilling.product_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;

    @PostMapping("/create-prduct")
    @ResponseStatus(HttpStatus.CREATED)
    public void createproduct(@RequestBody ProductRequest productRequest){
        productService.createproduct(productRequest);

    }

    @GetMapping("get-products")
    public ResponseEntity<List<ProductResponse>>getproducts(){
        try {
            List<ProductResponse> prodcutList=productService.getproducts();
            return ResponseEntity.ok(prodcutList);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }


    }

}
