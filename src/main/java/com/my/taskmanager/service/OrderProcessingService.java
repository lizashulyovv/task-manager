package com.my.taskmanager.service;

import com.my.taskmanager.consumer.OrderConsumer;
import com.my.taskmanager.model.Order;
import com.my.taskmanager.producer.OrderProducer;

import java.util.concurrent.*;

public class OrderProcessingService {

    private final BlockingQueue<Order> queue;
    private final ConcurrentHashMap<String, Order> processedOrders;
    private final ExecutorService executor;

    public OrderProcessingService() {
        this.queue = new LinkedBlockingQueue<>(10);
        this.processedOrders = new ConcurrentHashMap<>();
        this.executor = Executors.newFixedThreadPool(4);
    }

    public void start() {
        System.out.println("Система обработки заказов запущена\n");

        executor.submit(new OrderProducer(queue));
        executor.submit(new OrderConsumer(queue, processedOrders, "Consumer-1"));
        executor.submit(new OrderConsumer(queue, processedOrders, "Consumer-2"));
    }

    public void shutdown() {
        executor.shutdownNow();

        System.out.println("\nЗавершено");
        System.out.println("Всего обработано заказов: " + processedOrders.size());
    }

    public ConcurrentHashMap<String, Order> getProcessedOrders() {
        return processedOrders;
    }
}