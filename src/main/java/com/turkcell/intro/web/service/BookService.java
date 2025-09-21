package com.turkcell.intro.web.service;
import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.book.request.CreateBookRequest;
import com.turkcell.intro.web.dto.book.request.UpdateBookRequest;
import com.turkcell.intro.web.dto.book.response.CreatedBookResponse;
import com.turkcell.intro.web.dto.book.response.GetAllBookResponse;
import com.turkcell.intro.web.dto.book.response.GetByIdBookResponse;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.mapper.BookMapper;
import com.turkcell.intro.web.repository.BookRepository;
import com.turkcell.intro.web.repository.CategoryRepository;
import com.turkcell.intro.web.rules.BookBusinessRules;
import com.turkcell.intro.web.rules.ReservationBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing {@link Book} entities.
 */
@Service
public class BookService {
    private final BookRepository bookRepository;
    private final BookMapper bookMapper;
    private final BookBusinessRules bookBusinessRules;
    private final CategoryRepository categoryRepository;
    private final ReservationBusinessRules reservationBusinessRules;

    public BookService(BookRepository bookRepository,
                       CategoryRepository categoryRepository,
                       BookBusinessRules bookBusinessRules,
                       ReservationBusinessRules reservationBusinessRules,
                       BookMapper bookMapper) {
        this.bookRepository = bookRepository;
        this.categoryRepository = categoryRepository;
        this.bookBusinessRules = bookBusinessRules;
        this.reservationBusinessRules = reservationBusinessRules;
        this.bookMapper = bookMapper;
    }

    /**
     * Adds a new book to the system.
     *
     * @param createBookRequest the request containing details of the new book
     * @return a {@link CreatedBookResponse} with details of the created book
     */
    public CreatedBookResponse add(@Valid CreateBookRequest createBookRequest) {
        // ISBN benzersizlik kontrolü
        bookBusinessRules.bookIsbnMustBeUnique(createBookRequest.getIsbn());
        
        // Kopya sayıları kontrolü
        bookBusinessRules.checkBookCopies(createBookRequest.getTotalCopies(), createBookRequest.getAvailableCopies());

        Book book = bookMapper.createBookRequestToBook(createBookRequest);
        book = bookRepository.save(book);

        return bookMapper.bookToCreatedBookResponse(book);
    }

    /**
     * Updates an existing book with new information.
     *
     * @param updateBookRequest the request containing updated book details
     */
    public void update(@Valid UpdateBookRequest updateBookRequest) {
        Book book = bookRepository.findById(updateBookRequest.getId())
                .orElseThrow(() -> new BusinessException("Kitap " + updateBookRequest.getId() + " bulunamadı!"));
        
        // ISBN benzersizlik kontrolü (kendi ID'si hariç)
        if (!book.getIsbn().equals(updateBookRequest.getIsbn())) {
            bookBusinessRules.bookIsbnMustBeUnique(updateBookRequest.getIsbn(), updateBookRequest.getId());
        }
        
        // Kopya sayıları kontrolü
        bookBusinessRules.checkBookCopies(updateBookRequest.getTotalCopies(), updateBookRequest.getAvailableCopies());
        
        book.setIsbn(updateBookRequest.getIsbn());
        book.setTitle(updateBookRequest.getTitle());
        book.setAuthor(updateBookRequest.getAuthor());
        book.setStatus(updateBookRequest.getStatus());
        book.setAvailableCopies(updateBookRequest.getAvailableCopies());
        book.setTotalCopies(updateBookRequest.getTotalCopies());
        book.setPublishDate(updateBookRequest.getPublishDate());

        bookRepository.save(book);
    }

    /**
     * Retrieves a book by its ID.
     *
     * @param id the unique identifier of the book
     * @return a {@link GetByIdBookResponse} containing details of the found book
     */
    public GetByIdBookResponse getById(@Valid int id) {
        Book book = bookRepository.findById(id).
                orElseThrow(()-> new BusinessException("Kitap " + id + " bulunamadı!"));

        return bookMapper.getByIdBookResponse(book);
    }

    /**
     * Retrieves all books in the system.
     *
     * @return a list of {@link GetAllBookResponse} objects representing all books
     */
    public List<GetAllBookResponse> getAll() {
        List<Book> books = bookRepository.findAll();
        return bookMapper.getAllBooksResponse(books);
    }

    /**
     * Deletes a book by its ID.
     *
     * @param id the unique identifier of the book to delete
     */
    public void delete(@Valid int id) {bookRepository.deleteById(id);}

    /**
     * Updates the total and available copy counts of a book by applying a delta.
     *
     * @param id the unique identifier of the book
     * @param delta the change in the number of copies (can be positive or negative)
     */
    public void updateBookCopies(int id, int delta) {
        Book book = bookRepository.findById(id).
                orElseThrow(()-> new BusinessException("Kitap " + id + " bulunamadı!"));

        int newTotalCopies = book.getTotalCopies() + delta;
        int newAvailableCopies = book.getAvailableCopies() + delta;
        bookBusinessRules.checkBookCopies(newTotalCopies, newAvailableCopies);
        book.setAvailableCopies(newAvailableCopies);
        book.setTotalCopies(newTotalCopies);

        bookRepository.save(book);

        if (newAvailableCopies > 0) {
            reservationBusinessRules.assignPickupWindowToFirstActiveReservation(book);
        }

        reservationBusinessRules.checkAndCancelExpiredReservations(book);
    }

    /**
     * Retrieves books filtered by ISBN, title, author, and availability.
     *
     * @param isbn the ISBN filter (nullable)
     * @param title the title filter (nullable)
     * @param author the author filter (nullable)
     * @param status whether the book should be available or not (nullable)
     * @return a list of {@link GetAllBookResponse} objects matching the filters
     */
    public List<GetAllBookResponse> getAll(String isbn, String title, String author, Status status) {
        List<Book> books = bookRepository.findByFilters(isbn, title, author, status);
        return bookMapper.getAllBooksResponse(books);
    }
}