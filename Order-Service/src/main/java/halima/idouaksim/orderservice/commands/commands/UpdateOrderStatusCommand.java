package halima.idouaksim.orderservice.commands.commands;

import halima.idouaksim.orderservice.enums.OrderStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateOrderStatusCommand(

        @TargetAggregateIdentifier
        String id,

        OrderStatus status

) {
}