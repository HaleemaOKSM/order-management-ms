package halima.idouaksim.orderservice.models;

public record Customer(
        String id,
        String name,
        String address,
        String email,
        String phone
) {
}