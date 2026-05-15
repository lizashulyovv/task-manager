package com.my.taskmanager.consumer;

import com.my.taskmanager.model.Order;
import org.junit.jupiter.api.Test;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

class OrderConsumerTest {

    @Test
    void testConsumerProcessesOrder() throws InterruptedException {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        ConcurrentHashMap<String, Order> processed = new ConcurrentHashMap<>();

        OrderConsumer consumer = new OrderConsumer(queue, processed, "Test");

        Order order = new Order("TEST-1", "срочный", "Тест");
        queue.put(order);

        Thread t = new Thread(consumer);
        t.start();
        Thread.sleep(600);
        t.interrupt();
        t.join(1000);

        assertTrue(processed.containsKey("TEST-1"));
    }
}