package com.my.taskmanager.service;

import com.my.taskmanager.annotation.NotNull;
import com.my.taskmanager.annotation.OrderType;
import com.my.taskmanager.model.Order;

import java.lang.reflect.Field;

public class OrderValidator {

    public static boolean validate(Order order) {
        if (order == null) {
            return false;
        }

        try {
            for (Field field : Order.class.getDeclaredFields()) {
                if (field.isAnnotationPresent(NotNull.class)) {
                    NotNull notNullAnn = field.getAnnotation(NotNull.class);
                    if (notNullAnn.value()) {
                        field.setAccessible(true);
                        Object value = field.get(order);

                        if (value == null) {
                            System.err.println("Ошибка валидации: поле '" + field.getName() + "' не может быть null!");
                            return false;
                        }
                    }
                }
            }

            if (Order.class.isAnnotationPresent(OrderType.class)) {
                OrderType orderTypeAnn = Order.class.getAnnotation(OrderType.class);

                boolean validType = false;
                String orderType = order.getType();

                for (String allowedType : orderTypeAnn.value()) {
                    if (allowedType.equalsIgnoreCase(orderType)) {
                        validType = true;
                        break;
                    }
                }

                if (!validType) {
                    System.err.println("Ошибка валидации: неверный тип заказа '" + orderType + "'");
                    return false;
                }
            }

            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}