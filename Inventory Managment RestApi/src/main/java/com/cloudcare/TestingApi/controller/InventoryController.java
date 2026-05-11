package com.cloudcare.TestingApi.controller;

import com.cloudcare.TestingApi.model.InventoryResponse;
import com.cloudcare.TestingApi.model.QuantityRequest;
import com.cloudcare.TestingApi.services.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @PostMapping("/{productId}/add")
    public ResponseEntity<InventoryResponse>addStock(
            @PathVariable String productId,
            @RequestBody QuantityRequest request){

        int updatedStock = inventoryService.addStock(productId,request.getQuantity());
        return ResponseEntity.ok(new InventoryResponse(productId,updatedStock,"stock successfully update"));
    }

   // 2 fulfil order
    @PostMapping("/{productId}/fullfill")
    public ResponseEntity<InventoryResponse>fullfillOrder(
            @PathVariable String productId,
            @RequestBody QuantityRequest request){

        int updatedStock = inventoryService.fullfill(productId,request.getQuantity());
        return ResponseEntity.ok(new InventoryResponse(productId,updatedStock,"order fullfill successfully "));
    }

    // 3 get stock

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryResponse> getStock(@PathVariable String productId){
        int stock = inventoryService.getStock(productId);
        return ResponseEntity.ok(new InventoryResponse(productId,stock,"Current Stock"));
    }


}
