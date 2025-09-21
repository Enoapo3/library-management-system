package com.turkcell.intro.web.repository;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.enums.Status;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Integer> {

    boolean existsByIsbn(String isbn);

    Optional<Book> findByIsbn(String isbn);

    Page<Book> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Book> findByAuthorContainingIgnoreCase(String author, Pageable pageable);

    Page<Book> findByStatus(Status status, Pageable pageable);

    // Filtreleme için özel sorgu metotları
    @Query("SELECT b FROM Book b WHERE " +
            "(:isbn IS NULL OR b.isbn = :isbn) AND " +
            "(:title IS NULL OR UPPER(CAST(b.title AS string)) LIKE CONCAT('%', UPPER(CAST(:title AS string)), '%')) AND " +
            "(:author IS NULL OR UPPER(CAST(b.author AS string)) LIKE CONCAT('%', UPPER(CAST(:author AS string)), '%')) AND " +
            "(:status IS NULL OR b.status = :status)")
    List<Book> findByFilters(@Param("isbn") String isbn,
                             @Param("title") String title,
                             @Param("author") String author,
                             @Param("status") Status status);
}