package halima.idouaksim.customerservice.commands.dto;

public record AddCustomerRequestDTO(
        String name,
        String address,
        String email,
        String phone
) {
}