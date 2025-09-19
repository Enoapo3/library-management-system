package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.repository.BookRepository;
import org.springframework.stereotype.Component;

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
        if(bookRepository.findByIsbn(isbn)!=null){
            throw new BusinessException("Book ISBN already exists! :" + isbn);
        }
    }
    /**
     *  Mevcut kopya sayısı toplam kopya sayısını geçemez.
     */
    public void checkBookCopies(int totalCopies, int availableCopies) {
        if(totalCopies<availableCopies){
            throw new BusinessException("Total copies less than available copies!");
        }
        if(availableCopies<0){
            throw new BusinessException("Available copies less than zero!");
        }
    }

    /**
     *
     */


}
