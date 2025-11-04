package com.example.inventory_service.inventory_service;

import com.example.inventory_service.inventory_service.model.Inventory;
import com.example.inventory_service.inventory_service.repo.InventoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

//import org.springframework.cloud.netflix.eureka.EnableEurekaClient;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
//@EnableEurekaClient
public class InventoryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

//    @Bean
//    public CommandLineRunner loaditems(InventoryRepository inventoryRepository){
//        return args -> {
//            Inventory inventory=new Inventory();
//            inventory.setSkuCode("Iphone_13");
//            inventory.setQuantity(38);
//
//            Inventory inventory1=new Inventory();
//            inventory1.setSkuCode("vivo");
//            inventory1.setQuantity(0);
//            inventoryRepository.save(inventory);
//            inventoryRepository.save(inventory1);
//        };
//    }

}
