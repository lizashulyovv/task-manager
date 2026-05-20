package com.my.taskmanager;

import com.my.taskmanager.service.OrderProcessingService;

public class Main {

    public static void main(String[] args) {
        OrderProcessingService service = new OrderProcessingService();

        service.start();

        try {
            Thread.sleep(12000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        service.shutdown();
    }
}