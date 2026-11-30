package halima.idouaksim.customerservice.query.repository;

import halima.idouaksim.customerservice.query.entities.Customer;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, String> {

}