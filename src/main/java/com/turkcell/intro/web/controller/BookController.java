package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.book.request.CreateBookRequest;
import com.turkcell.intro.web.dto.book.response.CreatedBookResponse;
import com.turkcell.intro.web.dto.book.response.GetAllBookResponse;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.service.BookService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Creates a new book in the system.
     *
     * @param request the request body containing book details
     * @return a {@link CreatedBookResponse} representing the created book
     */
    @PostMapping
    public CreatedBookResponse add(@Valid @RequestBody CreateBookRequest request) {
        return bookService.add(request);
    }

    /**
     * Updates the number of available and total copies for a given book.
     *
     * @param id    the ID of the book whose copies will be updated
     * @param delta the number to add (positive) or subtract (negative) from
     *              the current available and total copies
     */
    @PatchMapping("/{id}/copies")
    public void updateBookCopies(@PathVariable int id, @RequestParam int delta) {
        bookService.updateBookCopies(id, delta);
    }

    /**
     * Retrieves a list of books filtered by the given parameters.
     *
     * @param isbn   optional ISBN filter
     * @param title  optional title filter (partial or full match)
     * @param author optional author filter (partial or full match)
     * @param status optional book {@link Status} filter
     * @return a list of {@link GetAllBookResponse} objects matching the filters
     */
    @GetMapping
    public List<GetAllBookResponse> getAll(
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Status status) {
        return bookService.getAll(isbn, title, author, status);
    }
}