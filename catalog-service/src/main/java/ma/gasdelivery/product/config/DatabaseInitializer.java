package ma.gasdelivery.product.config;

import lombok.RequiredArgsConstructor;
import ma.gasdelivery.product.entity.Category;
import ma.gasdelivery.product.entity.Product;
import ma.gasdelivery.product.repository.CategoryRepository;
import ma.gasdelivery.product.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class DatabaseInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0) {
            return;
        }

        Category gaz = categoryRepository.save(new Category(null, "Gaz domestique"));
        Category accessoires = categoryRepository.save(new Category(null, "Accessoires"));
        Category tuyaux = categoryRepository.save(new Category(null, "Tuyaux"));
        Category detendeurs = categoryRepository.save(new Category(null, "Détendeurs"));

        productRepository.save(new Product(null, "Bouteille de gaz 3 kg", new BigDecimal("40.00"), new BigDecimal("32.00"), 50, gaz));
        productRepository.save(new Product(null, "Bouteille de gaz 12 kg", new BigDecimal("100.00"), new BigDecimal("85.00"), 30, gaz));
        productRepository.save(new Product(null, "Tuyau gaz 1,5 m", new BigDecimal("35.00"), new BigDecimal("25.00"), 80, tuyaux));
        productRepository.save(new Product(null, "Détendeur butane", new BigDecimal("60.00"), new BigDecimal("45.00"), 40, detendeurs));
        productRepository.save(new Product(null, "Collier de serrage", new BigDecimal("5.00"), new BigDecimal("2.50"), 200, accessoires));
        productRepository.save(new Product(null, "Détecteur de fuite de gaz", new BigDecimal("150.00"), new BigDecimal("110.00"), 15, accessoires));
    }
}