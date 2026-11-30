package halima.idouaksim.inventoryservice.events;

import halima.idouaksim.inventoryservice.enums.ProductStatus;

public record ProductUpdatedEvent(
        String id,
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}