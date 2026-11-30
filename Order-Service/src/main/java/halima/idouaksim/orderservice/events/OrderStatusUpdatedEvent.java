package halima.idouaksim.orderservice.events;

import halima.idouaksim.orderservice.enums.OrderStatus;

public record OrderStatusUpdatedEvent(
        String id,
        OrderStatus status
) {
}