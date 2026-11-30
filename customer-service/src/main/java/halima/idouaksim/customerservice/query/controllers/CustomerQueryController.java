package halima.idouaksim.customerservice.query.controllers;

import halima.idouaksim.customerservice.query.entities.Customer;
import halima.idouaksim.customerservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query/customers")
@RequiredArgsConstructor
public class CustomerQueryController {

    private final QueryGateway queryGateway;

    @GetMapping("/all")
    public CompletableFuture<List<Customer>> getAllCustomers() {

        return queryGateway.query(
                new GetAllCustomersQuery(),
                ResponseTypes.multipleInstancesOf(Customer.class)
        );
    }

    @GetMapping("/{id}")
    public CompletableFuture<ResponseEntity<Customer>> getCustomerById(
            @PathVariable String id) {

        return queryGateway.query(
                new GetCustomerByIdQuery(id),
                ResponseTypes.instanceOf(Customer.class)
        ).thenApply(customer ->
                customer == null
                        ? ResponseEntity.notFound().build()
                        : ResponseEntity.ok(customer)
        );
    }
}