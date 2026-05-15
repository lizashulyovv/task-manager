package com.my.taskmanager.model;

import com.my.taskmanager.annotation.OrderType;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    void testOrderCreation() {
        Order order = new Order("ORD-999", "срочный", "Тестовый заказ");
        assertNotNull(order);
        assertEquals("ORD-999", order.getId());
        assertEquals("срочный", order.getType());
        assertEquals("Тестовый заказ", order.getDescription());
        assertTrue(order.getCreatedAt() > 0);
    }

    @Test
    void testNormalOrder() {
        Order order = new Order("ORD-888", "Обычный", "Обычный заказ");
        assertEquals("Обычный", order.getType());
    }
}