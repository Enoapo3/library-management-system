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

    // Custom query methods for filtering
    @Query("SELECT b FROM Book b WHERE " +
            "(:isbn IS NULL OR b.isbn = :isbn) AND " +
            "(:title IS NULL OR LOWER(b.title) LIKE LOWER(CONCAT('%', :title, '%'))) AND " +
            "(:author IS NULL OR LOWER(b.author) LIKE LOWER(CONCAT('%', :author, '%'))) AND" +
        "(:status IS NULL OR (CASE WHEN :available = 'available' THEN b.availableCopies > 0 ELSE b.availableCopies = 0 END))")
    List<Book> findByFilters(@Param("isbn") String isbn,
                             @Param("title") String title,
                             @Param("author") String author,
                             @Param("status") String available);
}

}
