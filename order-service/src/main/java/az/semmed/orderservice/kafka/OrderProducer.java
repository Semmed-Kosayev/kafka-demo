package az.semmed.orderservice.kafka;

import az.semmed.events.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderProducer {

    private static final String TOPIC = "orders-topic";

    private final KafkaTemplate<String, OrderCreatedEvent> kafkaTemplate;

    public void sendOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent) {
        log.info("Sending OrderCreatedEvent to topic: {} with key: {}", TOPIC, orderCreatedEvent.orderId());
        kafkaTemplate.send(TOPIC, orderCreatedEvent.orderId(), orderCreatedEvent);
    }
}
