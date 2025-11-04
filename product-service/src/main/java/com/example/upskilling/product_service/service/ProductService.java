package com.example.upskilling.product_service.service;

import com.example.upskilling.product_service.dto.ProductRequest;
import com.example.upskilling.product_service.dto.ProductResponse;
import com.example.upskilling.product_service.model.Product;
import com.example.upskilling.product_service.repo.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    public void createproduct(ProductRequest productRequest){
        Product p=Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .build();
        productRepository.save(p);
        log.info("Product is added {}",p.getId());


    }

    public List<ProductResponse> getproducts() {
        List<Product> productslist= productRepository.findAll();
        return productslist.stream().map(this::mapToProductrespose).toList();
    }

    private ProductResponse mapToProductrespose(Product product) {
        ProductResponse p=ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .build();
        return p;
    }
}
