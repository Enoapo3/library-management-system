package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.repository.BookRepository;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class BookBusinessRules {
    private final BookRepository bookRepository;

    public BookBusinessRules(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    /**
     * ISBN Benzersiz olma kuralı
     */
    public void bookIsbnMustBeUnique(String isbn){
        if(bookRepository.findByIsbn(isbn).isPresent()){
            throw new BusinessException("Böyle bir ISBN zaten mevcut :" + isbn);
        }
    }
    
    /**
     * ISBN Benzersiz olma kuralı (güncelleme için)
     */
    public void bookIsbnMustBeUnique(String isbn, int bookId){
        Optional<Book> existingBook = bookRepository.findByIsbn(isbn);
        if(existingBook.isPresent() && existingBook.get().getId() != bookId){
            throw new BusinessException("Böyle bir ISBN zaten mevcut :" + isbn);
        }
    }

    /**
     * Mevcut kopya sayısı toplam kopya sayısını geçemez ve negatif olamaz.
     */
    public void checkBookCopies(int totalCopies, int availableCopies) {
        if(totalCopies < 0){
            throw new BusinessException("Toplam kopya sayısı negatif olamaz!");
        }
        if(availableCopies < 0){
            throw new BusinessException("Uygun kopya sayısı negatif olamaz!");
        }
        if(availableCopies > totalCopies){
            throw new BusinessException("Uygun kopya sayısı toplam kopya sayısını geçemez!");
        }
    }

    /**
     * INACTIVE durumundaki kitap ödünç verilemez
     */
    public void inactiveBookCannotBeLoaned(Book book) {
        if(book.getStatus() == Status.INACTIVE){
            throw new BusinessException("Aktif olmayan kitap kiralanamaz!");
        }
    }

    /**
     * INACTIVE durumundaki kitap rezervasyon alınamaz
     */
    public void inactiveBookCannotBeReserved(Book book) {
        if(book.getStatus() == Status.INACTIVE){
            throw new BusinessException("Aktif olmayan kitap rezerve edilemez!");
        }
    }
}