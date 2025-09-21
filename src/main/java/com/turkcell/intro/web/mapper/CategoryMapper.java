package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.category.request.CreateCategoryRequest;
import com.turkcell.intro.web.dto.category.response.CreatedCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetAllCategoryResponse;
import com.turkcell.intro.web.dto.category.response.GetByIdCategoryResponse;
import com.turkcell.intro.web.entity.Category;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryMapper INSTANCE = Mappers.getMapper(CategoryMapper.class);

    Category createCategoryRequestToCategory(CreateCategoryRequest createCategoryRequest);

    CreatedCategoryResponse categoryToCreatedCategoryResponse(Category category);

    GetByIdCategoryResponse categoryToGetByIdCategoryResponse(Category category);

    List<GetAllCategoryResponse> categoryListToGetAllCategoryResponse(List<Category> categories);
}
