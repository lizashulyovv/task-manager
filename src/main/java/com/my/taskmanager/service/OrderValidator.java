package com.my.taskmanager.service;

import com.my.taskmanager.annotation.Validate;
import com.my.taskmanager.model.Order;

import java.lang.reflect.Field;

public class OrderValidator {

    public static boolean validate(Order order) {
        try {
            for (Field field : Order.class.getDeclaredFields()) {
                if (field.isAnnotationPresent(Validate.class)) {
                    Validate validateAnn = field.getAnnotation(Validate.class);
                    field.setAccessible(true);
                    Object value = field.get(order);

                    if (validateAnn.notNull() && value == null) {
                        System.err.println("Ошибка валидации: " + field.getName() + " не может быть null!");
                        return false;
                    }
                }
            }
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}