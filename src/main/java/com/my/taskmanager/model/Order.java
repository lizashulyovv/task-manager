package com.my.taskmanager.model;

import com.my.taskmanager.annotation.OrderType;
import com.my.taskmanager.annotation.Validate;

@OrderType("Обычный")
public class Order {

    @Validate(notNull = true)
    private String id;

    private String type;
    private String description;
    private long createdAt;

    public Order(String id, String type, String description) {
        this.id = id;
        this.type = type;
        this.description = description;
        this.createdAt = System.currentTimeMillis();
    }

    public String getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getDescription() {
        return description;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "Order{id='" + id + "', type='" + type + "', description='" + description + "'}";
    }
}