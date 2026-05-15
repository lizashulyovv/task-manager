package com.my.taskmanager.service;

import com.my.taskmanager.model.Order;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderValidatorTest {

    @Test
    void testValidOrder() {
        Order order = new Order("ORD-111", "Срочный", "Корректный заказ");
        assertTrue(OrderValidator.validate(order));
    }
}