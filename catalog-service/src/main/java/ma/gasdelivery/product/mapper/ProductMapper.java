package ma.gasdelivery.product.mapper;

import ma.gasdelivery.product.dto.ProductRequest;
import ma.gasdelivery.product.dto.ProductResponse;
import ma.gasdelivery.product.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {
        Product product = new Product();
        product.setName(request.name());
        product.setPrice(request.price());
        return product;
    }

    public ProductResponse toDTO(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getStock(),
                product.getCategory().getName()
        );
    }

    public void updateEntity(ProductRequest request, Product product) {
        product.setName(request.name());
        product.setPrice(request.price());
    }
}