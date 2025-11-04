package com.example.inventory_service.inventory_service.service;

import com.example.inventory_service.inventory_service.repo.InventoryRepository;
//import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Transactional(readOnly=true)
    public boolean isinstock(String skuCode){
        return inventoryRepository.findBySkuCode(skuCode).isPresent();
    }

}
