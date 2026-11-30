package halima.idouaksim.inventoryservice.commands.commands;

import halima.idouaksim.inventoryservice.enums.ProductStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;

public record UpdateProductCommand(
        @TargetAggregateIdentifier
        String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}