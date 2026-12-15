package ma.gasdelivery.product.repository;

import ma.gasdelivery.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCaseOrCategoryNameContainingIgnoreCase(
            String name, String categoryName);
}