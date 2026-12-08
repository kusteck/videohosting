package com.videohosting.api.controller;

import com.videohosting.api.model.Category;
import com.videohosting.api.service.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/categories")
@Tag(name = "Категории", description = "Управление категориями")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping
    @Operation(summary = "Получить все категории")
    public List<Category> getAll() { return categoryService.getAllCategories(); }

    @GetMapping("/{id}")
    @Operation(summary = "Получить категорию по ID")
    public Category getById(@PathVariable Integer id) { return categoryService.getCategoryById(id); }

    @PostMapping
    @Operation(summary = "Создать категорию")
    public Category create(@RequestBody Category category) { return categoryService.createCategory(category); }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить категорию")
    public Category update(@PathVariable Integer id, @RequestBody Category category) {
        return categoryService.updateCategory(id, category);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить категорию")
    public void delete(@PathVariable Integer id) { categoryService.deleteCategory(id); }
}