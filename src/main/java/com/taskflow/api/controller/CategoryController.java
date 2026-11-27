package com.taskflow.api.controller;

import com.taskflow.api.model.Category;
import com.taskflow.api.service.CategoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService service;

    public CategoryController(CategoryService service) { this.service = service; }

    @GetMapping
    public List<Category> getAll() { return service.getAll(); }

    @PostMapping
    public Category create(@RequestBody Category category) { return service.create(category); }
}
