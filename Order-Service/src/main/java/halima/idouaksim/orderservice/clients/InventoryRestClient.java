package halima.idouaksim.orderservice.clients;

import halima.idouaksim.orderservice.models.Product;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(
        name = "inventory-service",
        url = "${inventory.service.url}"
)
public interface InventoryRestClient {

    @GetMapping("/query/products/{id}")
    Product findProductById(
            @PathVariable("id") String id
    );
}