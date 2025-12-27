package services;

import entities.ProductEntity;
import entities.CategoryEntity;
import repositories.ProductRepository;
import repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public ProductEntity create(ProductEntity p) {
        return productRepository.save(p);
    }

    public ProductEntity update(Long id, ProductEntity p) {
        Optional<ProductEntity> existing = productRepository.findById(id);
        if (existing.isPresent()) {
            ProductEntity product = existing.get();
            product.setName(p.getName());
            product.setPrice(p.getPrice());
            product.setStock(p.getStock());
            product.setCategory(p.getCategory());
            return productRepository.save(product);
        }
        throw new RuntimeException("Product not found with id: " + id);
    }

    public void delete(Long id) {
        productRepository.deleteById(id);
    }

    public ProductEntity get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found with id: " + id));
    }

    public List<ProductEntity> list() {
        return productRepository.findAll();
    }

    public List<ProductEntity> listByCategory(Long categoryId) {
        return productRepository.findByCategory_Id(categoryId);  // ✅ CORRIGÉ ICI
    }
}