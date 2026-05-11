package com.cloudcare.TestingApi.model;

@Data
public class InventoryResponse {

    private String productId;
    private int stock;
    private String message;

    //constuctor
    public InventoryResponse(String productId, int stock, String message) {
        this.productId = productId;
        this.stock = stock;
        this.message = message;
    }

    // getter and setter
    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
