package com.example.upskilling.product_service;

import com.example.upskilling.product_service.dto.ProductRequest;
import com.example.upskilling.product_service.dto.ProductResponse;
import com.example.upskilling.product_service.repo.ProductRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@Testcontainers

@AutoConfigureMockMvc
class ProductServiceApplicationTests {

    @Container
    static MongoDBContainer mongoDBContainer=new MongoDBContainer("mongo:4.4.2");

    @DynamicPropertySource
    static void setproperties(DynamicPropertyRegistry dynamicPropertyRegistrary){
        dynamicPropertyRegistrary.add("spring.data.mongodb.uri",mongoDBContainer::getConnectionString);
    }

    @Autowired
    private MockMvc mockMvc;


    @Autowired
    ObjectMapper objectMapper;
    @Autowired
    ProductRepository productRepository;
	@Test
	void shouldCreateProduct() throws Exception {
        ProductRequest productRequest=getproductrequest();
        String productobjeststring=objectMapper.writeValueAsString(productRequest);
        mockMvc.perform(MockMvcRequestBuilders.post("/api/product/create-product")
                .contentType(MediaType.APPLICATION_JSON)
                .content(productobjeststring))
                .andExpect(status().isCreated());
        Assertions.assertEquals(1,productRepository.findAll().size());
        mockMvc.perform(MockMvcRequestBuilders.get("/api/product/get-product")).andExpect(status().isOk());

	}


    private ProductRequest getproductrequest() {
        return  ProductRequest.builder()
                .name("realme")
                .description("mobile")
                .price(BigDecimal.valueOf(12500))
                .build();
    }

}
