package com.my.taskmanager.producer;

import com.my.taskmanager.model.Order;
import com.my.taskmanager.service.OrderValidator;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class OrderProducer implements Runnable {

    private final BlockingQueue<Order> queue;
    private final AtomicInteger counter = new AtomicInteger(0);

    public OrderProducer(BlockingQueue<Order> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 15; i++) {
                String type = (i % 4 == 0) ? "Срочный" : "Обычный";

                Order order = new Order(
                        "ORD-" + counter.incrementAndGet(),
                        type,
                        "Заказ №" + (i + 1)
                );

                if (OrderValidator.validate(order)) {
                    queue.put(order);
                    System.out.println("➕ Producer создал: " + order);
                }

                Thread.sleep(400);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}