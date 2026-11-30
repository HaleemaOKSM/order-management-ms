package halima.idouaksim.customerservice.query.handlers;

import halima.idouaksim.customerservice.query.entities.Customer;
import halima.idouaksim.customerservice.query.repository.CustomerRepository;
import halima.idouaksim.customerservice.query.queries.*;

import lombok.RequiredArgsConstructor;

import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerQueryHandler {

    private final CustomerRepository customerRepository;

    @QueryHandler
    public List<Customer> handle(GetAllCustomersQuery query) {

        return customerRepository.findAll();
    }

    @QueryHandler
    public Customer handle(GetCustomerByIdQuery query) {

        return customerRepository.findById(query.id())
                .orElse(null);
    }
}
