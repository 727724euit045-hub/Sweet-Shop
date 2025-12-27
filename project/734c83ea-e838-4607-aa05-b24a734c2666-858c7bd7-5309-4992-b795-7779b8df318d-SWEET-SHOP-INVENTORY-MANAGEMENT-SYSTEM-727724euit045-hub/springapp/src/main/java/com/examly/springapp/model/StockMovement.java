package com.examly.springapp.model;

import jakarta.persistence.*;

@Entity
public class StockMovement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int stockMovementId;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne
    @JoinColumn(name = "warehouse_id")
    private Warehouse warehouse;

    private String movementType; // IN or OUT
    private int quantity;
    private java.time.LocalDateTime movementDate;

    public StockMovement() {
        //
    }

    public int getStockMovementId() {
        return stockMovementId;
    }

    public void setStockMovementId(int stockMovementId) {
        this.stockMovementId = stockMovementId;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(Warehouse warehouse) {
        this.warehouse = warehouse;
    }

    public String getMovementType() {
        return movementType;
    }

    public void setMovementType(String movementType) {
        this.movementType = movementType;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public java.time.LocalDateTime getMovementDate() {
        return movementDate;
    }

    public void setMovementDate(java.time.LocalDateTime movementDate) {
        this.movementDate = movementDate;
    }
}