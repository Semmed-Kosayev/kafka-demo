package az.semmed.notificationservice.kafka;

import az.semmed.events.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderConsumer {

    private static final String TOPIC = "orders-topic";
    private static final String GROUP_ID = "notification-group";

    @KafkaListener(topics = TOPIC, groupId = GROUP_ID)
    public void receiveOrderCreatedEvent(OrderCreatedEvent orderCreatedEvent) {
        log.info("Received order created event with id: {}", orderCreatedEvent.orderId());
        //assume there is logic here
        log.info("--- sending notification for order id {}", orderCreatedEvent.orderId());
        log.info("--- notification sent!");
    }
}
