package com.my.taskmanager.consumer;

import com.my.taskmanager.model.Order;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class OrderConsumer implements Runnable {

    private final BlockingQueue<Order> queue;
    private final ConcurrentHashMap<String, Order> processedOrders;
    private final String name;

    public OrderConsumer(BlockingQueue<Order> queue,
                         ConcurrentHashMap<String, Order> processedOrders,
                         String name) {
        this.queue = queue;
        this.processedOrders = processedOrders;
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = queue.take();
                if (order.getType().equals("срочный")) {
                    Thread.sleep(150);
                } else {
                    Thread.sleep(600);
                }

                processedOrders.put(order.getId(), order);
                System.out.println("   " + name + " обработал: " + order);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " остановлен");
            Thread.currentThread().interrupt();
        }
    }
}