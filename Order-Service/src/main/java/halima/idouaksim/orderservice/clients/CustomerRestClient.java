package halima.idouaksim.orderservice.clients;

import halima.idouaksim.orderservice.models.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "customer-service",
        url = "${customer.service.url}"
)
public interface CustomerRestClient {

    @GetMapping("/query/customers/{id}")
    Customer findCustomerById(
            @PathVariable("id") String id
    );
}