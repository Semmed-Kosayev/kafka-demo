package az.semmed.events;

import java.math.BigDecimal;

public record OrderCreatedEvent(
        String orderId,
        String productId,
        int quantity,
        BigDecimal price
) {
}
