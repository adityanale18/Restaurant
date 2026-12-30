package com.aquanta.restaurant.orders.entity;

public class RestaurantOrder {
    private Long id;
    private Long tableId;
    private String status;

    public RestaurantOrder() {}

    public RestaurantOrder(Long tableId, String status) {
        this.tableId = tableId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTableId() {
        return tableId;
    }

    public void setTableId(Long tableId) {
        this.tableId = tableId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
