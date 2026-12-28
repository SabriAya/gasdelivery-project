package ma.gasdelivery.product.service;

import lombok.RequiredArgsConstructor;
import ma.gasdelivery.product.dto.ProductRequest;
import ma.gasdelivery.product.dto.ProductResponse;
import ma.gasdelivery.product.entity.Category;
import ma.gasdelivery.product.entity.Product;
import ma.gasdelivery.product.exception.ResourceNotFoundException;
import ma.gasdelivery.product.mapper.ProductMapper;
import ma.gasdelivery.product.repository.CategoryRepository;
import ma.gasdelivery.product.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public ProductResponse findById(Long id) {
        return productMapper.toDTO(getProduct(id));
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> findAll(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(productMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> search(String keyword) {
        return productRepository.searchByKeyword(keyword)
                .stream()
                .map(productMapper::toDTO)
                .toList();
    }

    public ProductResponse create(ProductRequest request) {
        Category category = getCategory(request.categoryId());
        Product product = productMapper.toEntity(request);
        product.setCategory(category);
        return productMapper.toDTO(productRepository.save(product));
    }

    public ProductResponse update(Long id, ProductRequest request) {
        Product product = getProduct(id);
        Category category = getCategory(request.categoryId());
        productMapper.updateEntity(request, product);
        product.setCategory(category);
        return productMapper.toDTO(productRepository.save(product));
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Produit introuvable avec l'id " + id);
        }
        productRepository.deleteById(id);
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Produit introuvable avec l'id " + id));
    }

    private Category getCategory(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Catégorie introuvable avec l'id " + id));
    }
}