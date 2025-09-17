package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.category.request.CreateCategoryRequest;
import com.turkcell.intro.web.dto.category.request.UpdateCategoryRequest;
import com.turkcell.intro.web.dto.category.response.CreatedCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetAllCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetByIdCategoryResponse;
import com.turkcell.intro.web.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedCategoryResponse add(@Valid CreateCategoryRequest createCategoryRequest) {
        return categoryService.add(createCategoryRequest);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public GetByIdCategoryResponse update(@Valid UpdateCategoryRequest updateCategoryRequest) {
        return categoryService.update(updateCategoryRequest);
    }

    @GetMapping("/{id}")
    public GetByIdCategoryResponse getById(@PathVariable int id) {
        return categoryService.getById(id);
    }

    @GetMapping
    public List<GetAllCategoryResponse> getAll() {
        return categoryService.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        categoryService.delete(id);
    }
}
