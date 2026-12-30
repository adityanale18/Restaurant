package com.aquanta.restaurant.tables.entity;

public class RestaurantTable {
    private Long id;
    private String name;
    private int capacity;
    private boolean occupied;

    public RestaurantTable() {}

    public RestaurantTable(String name, int capacity, boolean occupied) {
        this.name = name;
        this.capacity = capacity;
        this.occupied = occupied;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }
}
