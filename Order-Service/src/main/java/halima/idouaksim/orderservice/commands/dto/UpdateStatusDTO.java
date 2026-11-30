package halima.idouaksim.orderservice.commands.dto;

import halima.idouaksim.orderservice.enums.OrderStatus;

public record UpdateStatusDTO(
        OrderStatus status
) {
}