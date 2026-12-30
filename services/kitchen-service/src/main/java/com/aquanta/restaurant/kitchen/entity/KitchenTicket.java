package com.aquanta.restaurant.kitchen.entity;

public class KitchenTicket {
    private Long id;
    private Long orderId;
    private String status;

    public KitchenTicket() {}

    public KitchenTicket(Long orderId, String status) {
        this.orderId = orderId;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
