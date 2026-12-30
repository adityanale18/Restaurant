package com.aquanta.restaurant.billing.entity;

import java.math.BigDecimal;

public class Bill {
    private Long id;
    private Long orderId;
    private BigDecimal total;
    private boolean paid;

    public Bill() {}

    public Bill(Long orderId, BigDecimal total, boolean paid) {
        this.orderId = orderId;
        this.total = total;
        this.paid = paid;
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

    public BigDecimal getTotal() {
        return total;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
    }
}
