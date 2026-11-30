package halima.idouaksim.customerservice.commands.dto;

public record UpdateCustomerRequestDTO(
        String name,
        String address,
        String email,
        String phone
) {
}