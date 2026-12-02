package com.taskflow.api.service;

import com.taskflow.api.exception.DuplicateResourceException;
import com.taskflow.api.exception.ResourceNotFoundException;
import com.taskflow.api.dto.CategoryRequestDTO;
import com.taskflow.api.dto.CategoryResponseDTO;
import com.taskflow.api.model.Category;
import com.taskflow.api.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    private final CategoryRepository repository;

    public CategoryService(CategoryRepository repository) { this.repository = repository; }

    public List<CategoryResponseDTO> getAll() {
        return repository.findAll().stream().map(CategoryResponseDTO::fromEntity).toList();
    }

    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new DuplicateResourceException("La categoria ya existe");
        }
        return CategoryResponseDTO.fromEntity(repository.save(new Category(dto.name(), dto.description())));
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ResourceNotFoundException("No existe la categoria " + id);
        repository.deleteById(id);
    }
}
