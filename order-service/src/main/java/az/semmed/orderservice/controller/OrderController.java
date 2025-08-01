package az.semmed.orderservice.controller;

import az.semmed.events.OrderCreatedEvent;
import az.semmed.orderservice.kafka.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderProducer orderProducer;

    @PostMapping
    public ResponseEntity<String> placeOrder(@RequestBody OrderCreatedEvent order) {
        // no saving to database, for simplicity
        orderProducer.sendOrderCreatedEvent(order);

        return ResponseEntity.ok("Order created and sent to kafka!");
    }
}
