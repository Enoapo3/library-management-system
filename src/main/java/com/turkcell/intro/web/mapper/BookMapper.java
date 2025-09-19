package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.book.request.CreateBookRequest;
import com.turkcell.intro.web.dto.book.response.CreatedBookResponse;
import com.turkcell.intro.web.dto.book.request.UpdateBookRequest;
import com.turkcell.intro.web.dto.book.response.GetAllBookResponse;
import com.turkcell.intro.web.dto.book.response.GetByIdBookResponse;
import com.turkcell.intro.web.entity.Book;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;
import org.springframework.stereotype.Component;

import java.util.List;

@Mapper(componentModel = "spring")

public interface BookMapper {

    BookMapper INSTANCE = Mappers.getMapper(BookMapper.class);

    @Mapping(target="category.id", source="categoryId")
    Book createBookRequestToBook (CreateBookRequest createBookRequest);

    @Mapping(target="categoryId",source="category.id")
    CreatedBookResponse bookToCreatedBookResponse (Book book);

    @Mapping(target="categoryId",source="category.id")
    GetByIdBookResponse getByIdBookResponse(Book book);

    @Mapping(target="categoryId",source="category.id")
    List<GetAllBookResponse> getAllBooksResponse(List<Book> books);
}
