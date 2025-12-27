package services;

import entities.CategoryEntity;
import repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public CategoryEntity create(CategoryEntity c) {
        return categoryRepository.save(c);
    }

    public CategoryEntity update(Long id, CategoryEntity c) {
        Optional<CategoryEntity> existing = categoryRepository.findById(id);
        if (existing.isPresent()) {
            CategoryEntity category = existing.get();
            category.setName(c.getName());
            category.setDescription(c.getDescription());
            return categoryRepository.save(category);
        }
        throw new RuntimeException("Category not found with id: " + id);
    }

    public void delete(Long id) {
        categoryRepository.deleteById(id);
    }

    public CategoryEntity get(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
    }

    public List<CategoryEntity> list() {
        return categoryRepository.findAll();
    }
}