package halima.idouaksim.orderservice.events;

import halima.idouaksim.orderservice.commands.dto.OrderItemDTO;
import halima.idouaksim.orderservice.enums.OrderStatus;

import java.time.LocalDate;
import java.util.List;

public record OrderCreatedEvent(
        String id,
        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        OrderStatus status,
        List<OrderItemDTO> items
) {
}