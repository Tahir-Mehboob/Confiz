package com.cloudcare.TestingApi.services;

import com.cloudcare.TestingApi.repository.InventoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class InventoryService {

    //in memory
    private final Map<String,Integer> inventory =new HashMap<>();

    public int addStock(String productId,int quantity){
        inventory.merge(productId,quantity,Integer::sum);
        return inventory.get(productId);
    }
}
