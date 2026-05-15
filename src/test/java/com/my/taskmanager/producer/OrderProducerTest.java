package com.my.taskmanager.producer;

import com.my.taskmanager.model.Order;
import org.junit.jupiter.api.Test;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import static org.junit.jupiter.api.Assertions.*;

class OrderProducerTest {

    @Test
    void testProducerCreatesBothTypes() {
        BlockingQueue<Order> queue = new LinkedBlockingQueue<>();
        OrderProducer producer = new OrderProducer(queue);
        producer.run();

        boolean hasUrgent = false;
        boolean hasNormal = false;

        for (Order o : queue) {
            if ("Срочный".equals(o.getType())) hasUrgent = true;
            if ("Обычный".equals(o.getType())) hasNormal = true;
        }

        assertTrue(hasUrgent);
        assertTrue(hasNormal);
    }
}