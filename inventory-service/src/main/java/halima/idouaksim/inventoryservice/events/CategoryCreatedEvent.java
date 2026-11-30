package halima.idouaksim.inventoryservice.events;

public record CategoryCreatedEvent(
        String id,
        String name,
        String description
) {
}