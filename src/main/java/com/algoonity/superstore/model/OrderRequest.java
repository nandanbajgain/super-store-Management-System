package com.algoonity.superstore.model;

import java.time.LocalDate;
import java.util.Objects;

public class OrderRequest {
    private String orderId;
    private String fromStoreId;
    private String toWarehouseId;
    private String itemCode;
    private int quantity;
    private LocalDate requestedDate;
    private OrderStatus status;

    public OrderRequest() {
        // Default constructor for Jackson
    }

    public OrderRequest(String orderId, String fromStoreId, String toWarehouseId, String itemCode, int quantity, LocalDate requestedDate, OrderStatus status) {
        this.orderId = orderId;
        this.fromStoreId = fromStoreId;
        this.toWarehouseId = toWarehouseId;
        this.itemCode = itemCode;
        this.quantity = quantity;
        this.requestedDate = requestedDate;
        this.status = status;
    }

    // Getters and Setters
    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getFromStoreId() {
        return fromStoreId;
    }

    public void setFromStoreId(String fromStoreId) {
        this.fromStoreId = fromStoreId;
    }

    public String getToWarehouseId() {
        return toWarehouseId;
    }

    public void setToWarehouseId(String toWarehouseId) {
        this.toWarehouseId = toWarehouseId;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDate getRequestedDate() {
        return requestedDate;
    }

    public void setRequestedDate(LocalDate requestedDate) {
        this.requestedDate = requestedDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    // equals, hashCode, toString
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        OrderRequest that = (OrderRequest) o;
        return Objects.equals(orderId, that.orderId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId);
    }

    @Override
    public String toString() {
        return "OrderRequest{" +
                "orderId='" + orderId + '\'' +
                ", fromStoreId='" + fromStoreId + '\'' +
                ", itemCode='" + itemCode + '\'' +
                ", quantity=" + quantity +
                ", status=" + status +
                '}';
    }
}
