package com.taskflow.api.service;

import com.taskflow.api.dto.CategoryRequestDTO;
import com.taskflow.api.dto.CategoryResponseDTO;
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

    public List<CategoryResponseDTO> getAll() {
        return repository.findAll().stream().map(CategoryResponseDTO::fromEntity).toList();
    }

    public CategoryResponseDTO create(CategoryRequestDTO dto) {
        if (repository.existsByNameIgnoreCase(dto.name())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "La categoria ya existe");
        }
        return CategoryResponseDTO.fromEntity(repository.save(new Category(dto.name(), dto.description())));
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
