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

    // POST /api/books → BookCreateRequest
    // Yeni bir kitap oluştur
    @PostMapping
    public CreatedBookResponse add(@Valid @RequestBody CreateBookRequest request) {
        return bookService.add(request);
    }

    // PATCH /api/books/{id}/copies?delta=+3 (stok artır/azalt)
    // Kitap kopya sayısını güncelle
    @PatchMapping("/{id}/copies")
    public void updateBookCopies(@PathVariable int id, @RequestParam int delta) {
        bookService.updateBookCopies(id, delta);
    }
    
    // GET /api/books?isbn=&title=&author=&available=true
    // Kitapları filtreleyerek getir
    @GetMapping
    public List<GetAllBookResponse> getAll(
            @RequestParam(required = false) String isbn,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) Boolean available) {
        Status status = available != null ? (available ? Status.ACTIVE : Status.INACTIVE) : null;
        return bookService.GetAllBooks(isbn, title, author, status);
    }
}