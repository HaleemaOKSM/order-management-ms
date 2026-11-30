package halima.idouaksim.orderservice.commands.commands;

import halima.idouaksim.orderservice.commands.dto.OrderItemDTO;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

import java.time.LocalDate;
import java.util.List;

public record CreateOrderCommand(

        @TargetAggregateIdentifier
        String id,

        String customerId,
        LocalDate orderDate,
        LocalDate deliveryDate,
        String deliveryAddress,
        List<OrderItemDTO> items

) {
}