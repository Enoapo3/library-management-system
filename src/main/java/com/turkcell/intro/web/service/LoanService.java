package com.turkcell.intro.web.service;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.entity.*;
import com.turkcell.intro.web.enums.LoanStatus;
import com.turkcell.intro.web.enums.Membership;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.mapper.LoanMapper;
import com.turkcell.intro.web.repository.BookRepository;
import com.turkcell.intro.web.repository.LoanRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.rules.BookBusinessRules;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;

@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final LoanMapper loanMapper;
    private final MemberBusinessRules memberBusinessRules;
    private final BookBusinessRules bookBusinessRules;

    public LoanService(
            LoanRepository loanRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository,
            LoanMapper loanMapper,
            MemberBusinessRules memberBusinessRules,
            BookBusinessRules bookBusinessRules
    ) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.loanMapper = loanMapper;
        this.memberBusinessRules = memberBusinessRules;
        this.bookBusinessRules = bookBusinessRules;
    }

    @Transactional
    public CreatedLoanResponse createLoan(CreateLoanRequest request) {
        // 1. Üye mevcut mu?
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new BusinessException("Üye bulunamadı."));

        // 2. Üye BANNED mı?
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);

        // 3. Ceza kontrolü (isteğe bağlı)

        // 4. Kitap mevcut mu?
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new BusinessException("Kitap bulunamadı."));

        // 5. Kitap ödünç verilebilir mi? (aktif mi?)
        bookBusinessRules.inactiveBookCannotBeLoaned(book);

        // 6. Kitap stokta mı?
        if (book.getAvailableCopies() <= 0) {
            throw new BusinessException("Stokta yeterli kitap yok.");
        }

        // 7. Aynı kitap tekrar ödünç alınamaz
        if (loanRepository.existsByMemberIdAndBookIdAndStatus(member.getId(), book.getId(), LoanStatus.OPEN)) {
            throw new BusinessException("Bu kitap zaten sizde açık görünüyor.");
        }

        // 8. Üyenin açık ödünç sayısı sınırı
        memberBusinessRules.checkLoanLimit(member);

        // 9. Loan oluştur
        Loan loan = new Loan();
        loan.setMember(member);
        loan.setBook(book);
        loan.setLoanDate(request.getLoanDate());

        // 10. Geri getirme tarihi hesapla (14 / 21 gün)
        int daysToAdd = (member.getMemberShip() == Membership.GOLD) ? 21 : 14;
        Date dueDate = addDays(request.getLoanDate(), daysToAdd);
        loan.setDueDate(dueDate);
        loan.setReturned(false);
        loan.setStatus(LoanStatus.OPEN);

        // 11. Kitap stok azalt
        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);

        // 12. Kaydet
        Loan savedLoan = loanRepository.save(loan);

        // 13. DTO'ya dön
        return loanMapper.toCreatedLoanResponse(savedLoan);
    }

    // Yardımcı metod: N gün ekler
    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_YEAR, days);
        return calendar.getTime();
    }
}