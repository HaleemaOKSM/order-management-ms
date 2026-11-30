package halima.idouaksim.orderservice.query.repository;

import halima.idouaksim.orderservice.query.entities.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository
        extends JpaRepository<OrderItem, String> {
}