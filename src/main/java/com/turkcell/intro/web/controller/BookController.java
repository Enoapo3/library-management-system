package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.book.request.CreateBookRequest;
import com.turkcell.intro.web.dto.book.response.CreatedBookResponse;
import com.turkcell.intro.web.service.BookService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public CreatedBookResponse add(@Valid @RequestBody CreateBookRequest request) {
        return bookService.add(request);
    }

    // PATCH /api/books/{id}/copies?delta=+3 (stok artır/azalt)
    @PatchMapping("/{id}/copies")
    public void updateBookCopies(@PathVariable int id, @RequestParam int delta) {

        bookService.updateBookCopies(id, delta);
    }
    //GET /api/books?isbn=&title=&author=&available=true
    /**
     * @GetMapping
     *     public List<GetAllBookResponse> getAll(@RequestParam(required = false) String isbn,
     *                                          @RequestParam(required = false) String title,
     *                                          @RequestParam(required = false) String author,
     *                                          @RequestParam(required = false) Boolean available) {
     *         return bookService.getAll(isbn, title, author, available);
     *     }
     */


}
