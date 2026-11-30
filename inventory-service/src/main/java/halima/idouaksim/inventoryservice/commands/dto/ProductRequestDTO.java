package halima.idouaksim.inventoryservice.commands.dto;

import halima.idouaksim.inventoryservice.enums.ProductStatus;

public record ProductRequestDTO(
        String name,
        double price,
        int quantity,
        ProductStatus status,
        String categoryId
) {
}