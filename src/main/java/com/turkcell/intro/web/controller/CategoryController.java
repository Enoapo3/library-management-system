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

    /**
     * Creates a new category.
     *
     * @param createCategoryRequest the request body containing category details
     * @return a {@link CreatedCategoryResponse} representing the created category
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedCategoryResponse add(@Valid CreateCategoryRequest createCategoryRequest) {
        return categoryService.add(createCategoryRequest);
    }

    /**
     * Updates an existing category.
     *
     * @param updateCategoryRequest the request body containing updated category details
     * @return a {@link GetByIdCategoryResponse} representing the updated category
     */
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public GetByIdCategoryResponse update(@Valid UpdateCategoryRequest updateCategoryRequest) {
        return categoryService.update(updateCategoryRequest);
    }

    /**
     * Retrieves a category by its ID.
     *
     * @param id the unique identifier of the category
     * @return a {@link GetByIdCategoryResponse} representing the category details
     */
    @GetMapping("/{id}")
    public GetByIdCategoryResponse getById(@PathVariable int id) {
        return categoryService.getById(id);
    }

    /**
     * Retrieves all categories.
     *
     * @return a list of {@link GetAllCategoryResponse} objects representing all categories
     */
    @GetMapping
    public List<GetAllCategoryResponse> getAll() {
        return categoryService.getAll();
    }

    /**
     * Deletes a category by its ID.
     *
     * @param id the unique identifier of the category to be deleted
     */
    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        categoryService.delete(id);
    }
}
