package com.taskflow.api.service;

import com.taskflow.api.model.Category;
import com.taskflow.api.repository.CategoryRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) { this.repository = repository; }

    public List<Category> getAll() { return repository.findAll(); }

    public Category create(Category category) {
        if (repository.existsByNameIgnoreCase(category.getName())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La categoria ya existe");
        }
        return repository.save(new Category(category.getName(), category.getDescription()));
    }
}
