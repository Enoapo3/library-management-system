package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.entity.Book;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.repository.FineRepository;
import com.turkcell.intro.web.repository.LoanRepository;
import org.springframework.stereotype.Component;

@Component
public class LoanBusinessRules {
    private final FineRepository fineRepository;
    private final LoanRepository loanRepository;

    public LoanBusinessRules(FineRepository fineRepository, LoanRepository loanRepository) {
        this.fineRepository = fineRepository;
        this.loanRepository = loanRepository;
    }

    /**
     * Kitap ödünç verilebilir mi? (availableCopies > 0)
     */
    public void bookMustBeAvailable(Book book) {
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessException("Stokta yeterli kitap yok.");
        }
    }

    /**
     * Üyenin açık cezası var mı kontrolü
     */
    public void memberMustNotHaveUnpaidFines(Member member) {
        boolean hasUnpaidFines = fineRepository.findByMemberId(member.getId())
                .stream()
                .anyMatch(fine -> !fine.isPaid());
        
        if (hasUnpaidFines) {
            throw new BusinessException("Üyenin açık cezası bulunduğu için yeni ödünç alamaz.");
        }
    }

    /**
     * Aynı üyenin aynı kitabı aynı anda 2 kez ödünç alması yasak
     */
    public void memberCannotBorrowSameBookTwice(Member member, Book book) {
        if (loanRepository.existsByMemberIdAndBookIdAndStatus(
                member.getId(), book.getId(), com.turkcell.intro.web.enums.LoanStatus.OPEN)) {
            throw new BusinessException("Bu kitap zaten sizde açık görünüyor.");
        }
    }
}