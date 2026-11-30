package halima.idouaksim.inventoryservice.commands.commands;

import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record DeleteProductCommand(
        @TargetAggregateIdentifier
        String id
) {
}