package com.turkcell.intro.web.service;

import com.turkcell.intro.web.dto.category.request.CreateCategoryRequest;
import com.turkcell.intro.web.dto.category.request.UpdateCategoryRequest;
import com.turkcell.intro.web.dto.category.response.CreatedCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetAllCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetByIdCategoryResponse;
import com.turkcell.intro.web.entity.Category;
import com.turkcell.intro.web.mapper.CategoryMapper;
import com.turkcell.intro.web.repository.CategoryRepository;
import com.turkcell.intro.web.rules.CategoryBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing {@link Category} entities.
 */
@Service
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final CategoryBusinessRules categoryBusinessRules;

    public CategoryService(CategoryRepository categoryRepository, CategoryMapper categoryMapper, CategoryBusinessRules categoryBusinessRules) {
        this.categoryRepository = categoryRepository;
        this.categoryBusinessRules = categoryBusinessRules;
        this.categoryMapper = CategoryMapper.INSTANCE;
    }

    /**
     * Adds a new category to the system.
     *
     * @param createCategoryRequest the request containing details of the new category
     * @return a {@link CreatedCategoryResponse} with details of the created category
     */
    public CreatedCategoryResponse add(@Valid CreateCategoryRequest createCategoryRequest) {
        Category category = categoryMapper.createCategoryRequestToCategory(createCategoryRequest);
        categoryRepository.save(category);

        return categoryMapper.categoryToCreatedCategoryResponse(category);
    }

    /**
     * Updates an existing category.
     *
     * @param updateCategoryRequest the request containing updated category details
     * @return a {@link GetByIdCategoryResponse} with updated category details
     */
    public GetByIdCategoryResponse update(@Valid UpdateCategoryRequest updateCategoryRequest) {
        Category category = categoryBusinessRules.categoryShouldExistWithGivenId(updateCategoryRequest.getId());
        category.setName(updateCategoryRequest.getName());

        category = categoryRepository.save(category);

        return categoryMapper.categoryToGetByIdCategoryResponse(category);
    }

    /**
     * Retrieves a category by its ID.
     *
     * @param id the unique identifier of the category
     * @return a {@link GetByIdCategoryResponse} containing details of the found category
     */
    public GetByIdCategoryResponse getById(int id) {
        Category category = categoryBusinessRules.categoryShouldExistWithGivenId(id);
        return categoryMapper.categoryToGetByIdCategoryResponse(category);
    }

    /**
     * Retrieves all categories in the system.
     *
     * @return a list of {@link GetAllCategoryResponse} objects representing all categories
     */
    public List<GetAllCategoryResponse> getAll() {
        List<Category> categories = categoryRepository.findAll();
        return categoryMapper.categoryListToGetAllCategoryResponse(categories);
    }

    /**
     * Deletes a category by its ID.
     *
     * @param id the unique identifier of the category to delete
     */
    public void delete(int id) { categoryRepository.deleteById(id); }
}
