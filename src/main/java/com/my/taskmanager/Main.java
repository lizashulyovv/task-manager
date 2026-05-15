package com.my.taskmanager;

import com.my.taskmanager.consumer.OrderConsumer;
import com.my.taskmanager.model.Order;
import com.my.taskmanager.producer.OrderProducer;

import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("Система обработки заказов запущена\n");

        BlockingQueue<Order> queue = new LinkedBlockingQueue<>(10);

        ConcurrentHashMap<String, Order> processedOrders = new ConcurrentHashMap<>();

        ExecutorService executor = Executors.newFixedThreadPool(4);

        executor.submit(new OrderProducer(queue));

        executor.submit(new OrderConsumer(queue, processedOrders, "Consumer-1"));
        executor.submit(new OrderConsumer(queue, processedOrders, "Consumer-2"));

        try {
            Thread.sleep(12000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        executor.shutdownNow();

        System.out.println("\n Завершено");
        System.out.println("Всего обработано заказов: " + processedOrders.size());
    }
}