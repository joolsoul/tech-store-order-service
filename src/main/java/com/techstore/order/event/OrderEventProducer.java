package com.techstore.order.event;

import com.techstore.order.entity.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendOrderCreated(Order order) {
        List<Long> productIds = order.getItems().stream()
                .map(item -> item.getProductId())
                .toList();

        var event = Map.of(
                "type", "ORDER_CREATED",
                "orderId", order.getId(),
                "userId", order.getUserId(),
                "productIds", productIds,
                "totalAmount", order.getTotalAmount().toString(),
                "timestamp", Instant.now().toString()
        );

        kafkaTemplate.send("order.events", order.getUserId().toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send ORDER_CREATED event: {}", ex.getMessage());
                    } else {
                        log.debug("ORDER_CREATED event sent for order {}", order.getId());
                    }
                });
    }

    public void sendOrderStatusChanged(Order order) {
        var event = Map.of(
                "type", "ORDER_STATUS_CHANGED",
                "orderId", order.getId(),
                "userId", order.getUserId(),
                "status", order.getStatus().name(),
                "timestamp", Instant.now().toString()
        );

        kafkaTemplate.send("order.events", order.getUserId().toString(), event)
                .whenComplete((result, ex) -> {
                    if (ex != null) {
                        log.error("Failed to send ORDER_STATUS_CHANGED event: {}", ex.getMessage());
                    } else {
                        log.debug("ORDER_STATUS_CHANGED event sent for order {}", order.getId());
                    }
                });
    }
}