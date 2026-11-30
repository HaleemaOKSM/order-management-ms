package halima.idouaksim.inventoryservice.query.repository;

import halima.idouaksim.inventoryservice.query.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, String> {
}