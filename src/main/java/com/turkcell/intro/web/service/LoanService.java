package com.turkcell.intro.web.service;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.request.ReturnLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetAllLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetLoanByIdResponse;
import com.turkcell.intro.web.entity.*;
import com.turkcell.intro.web.enums.LoanStatus;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.mapper.LoanMapper;
import com.turkcell.intro.web.repository.BookRepository;
import com.turkcell.intro.web.repository.FineRepository;
import com.turkcell.intro.web.repository.LoanRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.rules.BookBusinessRules;
import com.turkcell.intro.web.rules.LoanBusinessRules;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * Service layer for managing {@link Loan} entities.
 */
@Service
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final FineRepository fineRepository;
    private final LoanMapper loanMapper;
    private final MemberBusinessRules memberBusinessRules;
    private final BookBusinessRules bookBusinessRules;
    private final LoanBusinessRules loanBusinessRules;
    private final BookService bookService;
    private final FineService fineService;

    public LoanService(
            LoanRepository loanRepository,
            BookRepository bookRepository,
            MemberRepository memberRepository,
            FineRepository fineRepository,
            LoanMapper loanMapper,
            MemberBusinessRules memberBusinessRules,
            BookBusinessRules bookBusinessRules,
            LoanBusinessRules loanBusinessRules,
            BookService bookService,
            FineService fineService
    ) {
        this.loanRepository = loanRepository;
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.fineRepository = fineRepository;
        this.loanMapper = loanMapper;
        this.memberBusinessRules = memberBusinessRules;
        this.bookBusinessRules = bookBusinessRules;
        this.loanBusinessRules = loanBusinessRules;
        this.bookService = bookService;
        this.fineService = fineService;
    }

    /**
     * Creates a new loan (borrowing transaction) for a member.
     *
     * @param request the request containing loan details (member and book IDs, loan date)
     * @return a {@link CreatedLoanResponse} with details of the created loan
     */
    @Transactional
    public CreatedLoanResponse createLoan(CreateLoanRequest request) {
        // 1. Üye mevcut mu?
        Member member = memberRepository.findById(request.getMemberId())
                .orElseThrow(() -> new BusinessException("Üye bulunamadı."));

        // 2. Üye BANNED mı?
        memberBusinessRules.bannedMemberCannotBorrowOrReserve(member);

        // 3. Üyenin açık cezası var mı?
        loanBusinessRules.memberMustNotHaveUnpaidFines(member);

        // 4. Kitap mevcut mu?
        Book book = bookRepository.findById(request.getBookId())
                .orElseThrow(() -> new BusinessException("Kitap bulunamadı."));

        // 5. Kitap ödünç verilebilir mi? (aktif mi?)
        bookBusinessRules.inactiveBookCannotBeLoaned(book);

        // 6. Kitap stokta mı?
        loanBusinessRules.bookMustBeAvailable(book);

        // 7. Aynı kitap tekrar ödünç alınamaz
        loanBusinessRules.memberCannotBorrowSameBookTwice(member, book);

        // 8. Üyenin açık ödünç sayısı sınırı
        memberBusinessRules.checkLoanLimit(member);

        // 9. Loan oluştur
        Loan loan = new Loan();
        loan.setMember(member);
        loan.setBook(book);
        loan.setLoanDate(request.getLoanDate());

        // 10. Geri getirme tarihi hesapla (MembershipLevel'a göre gün sayısı)
        int daysToAdd = 14; // Varsayılan olarak 14 gün
        if (member.getMembershipLevel() != null) {
            daysToAdd = member.getMembershipLevel().getLoanDays();
        }
        Date dueDate = addDays(request.getLoanDate(), daysToAdd);
        loan.setDueDate(dueDate);
        loan.setReturned(false);
        loan.setStatus(LoanStatus.OPEN);

        // 11. Kitap stok azalt
        bookService.updateBookCopies(book.getId(), -1);

        // 12. Kaydet
        Loan savedLoan = loanRepository.save(loan);

        // 13. DTO'ya dön
        return loanMapper.toCreatedLoanResponse(savedLoan);
    }

    /**
     * Returns a borrowed book and closes the loan.
     *
     * @param request the request containing loan ID and return date
     */
    @Transactional
    public void returnLoan(ReturnLoanRequest request) {
        // 1. Loan mevcut mu?
        Loan loan = loanRepository.findById(request.getLoanId())
                .orElseThrow(() -> new BusinessException("Ödünç işlemi bulunamadı."));

        // 2. Loan zaten iade edilmiş mi?
        if (loan.isReturned()) {
            throw new BusinessException("Bu ödünç işlemi zaten iade edilmiş.");
        }

        // 3. İade tarihi dueDate'i aşıyorsa gecikme cezası oluştur
        if (request.getReturnDate().after(loan.getDueDate())) {
            createLateFee(loan, request.getReturnDate());
        }

        // 4. Loan'u güncelle
        loan.setReturnDate(request.getReturnDate());
        loan.setReturned(true);
        loan.setStatus(LoanStatus.CLOSED);

        // 5. Kitap stok artır
        bookService.updateBookCopies(loan.getBook().getId(), 1);

        // 6. Kaydet
        loanRepository.save(loan);
    }

    // Helper method: creates a late fee if a book is returned after its due date.
    private void createLateFee(Loan loan, Date returnDate) {
        // Gecikme gün sayısını hesapla
        long diffInMillies = Math.abs(returnDate.getTime() - loan.getDueDate().getTime());
        long diffDays = diffInMillies / (24 * 60 * 60 * 1000); // Milisaniyeyi güne çevir
        
        // Günlük 5₺ ceza
        double fineAmount = diffDays * 5.0;
        
        // Ceza oluştur
        Fine fine = new Fine();
        fine.setAmount(fineAmount);
        fine.setPaid(false);
        fine.setMember(loan.getMember());
        
        // Staff ataması (ilk staff'ı al)
        Staff staff = loan.getMember().getFines().isEmpty() ? null : 
            loan.getMember().getFines().get(0).getStaff();
        if (staff == null) {
            // Eğer staff yoksa repository'den bir tane al
            staff = fineRepository.findAll().stream()
                .filter(f -> f.getStaff() != null)
                .findFirst()
                .map(Fine::getStaff)
                .orElse(null);
        }
        fine.setStaff(staff);
        
        fineRepository.save(fine);
    }

    // Helper method: adds a number of days to a given date.
    private Date addDays(Date date, int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_YEAR, days);
        return calendar.getTime();
    }

    /**
     * Creates a fixed fine when a book is marked as LOST or DAMAGED.
     *
     * @param loanId the unique identifier of the loan
     * @param status the new status of the book (must be LOST or DAMAGED)
     * @param fixedAmount the fixed fine amount (e.g., replacement cost + processing fee)
     * @param description a description of the fine (reason, details)
     */
    @Transactional
    public void handleLostOrDamagedBook(int loanId, Status status, double fixedAmount, String description) {
        // 1. Loan mevcut mu?
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new BusinessException("Ödünç işlemi bulunamadı."));

        // 2. Loan zaten iade edilmiş mi?
        if (loan.isReturned()) {
            throw new BusinessException("Bu ödünç işlemi zaten iade edilmiş.");
        }

        // 3. Sadece LOST veya DAMAGED durumları için çalışır
        if (status != Status.LOST && status != Status.DAMAGED) {
            throw new BusinessException("Sadece LOST veya DAMAGED durumları için ceza oluşturulabilir.");
        }

        // 4. Kitap durumunu güncelle
        Book book = loan.getBook();
        book.setStatus(status);
        bookRepository.save(book);

        // 5. Loan'u CLOSED olarak işaretle
        loan.setReturned(true);
        loan.setStatus(LoanStatus.CLOSED);
        loanRepository.save(loan);

        // 6. Sabit ceza oluştur
        fineService.createFixedFine(loan.getMember().getId(), fixedAmount, description);
    }
    
    // Retrieves all loans of a specific member, optionally filtered by loan status.
    public List<GetAllLoanResponse> getLoansByMemberId(int memberId, LoanStatus status) {
        List<Loan> loans;
        
        if (status != null) {
            // Eğer durum belirtilmişse, hem üye kimliği hem de duruma göre filtrele
            loans = loanRepository.findByMemberIdAndStatus(memberId, status);
        } else {
            // Eğer durum belirtilmemişse, üyeye ait tüm ödünç işlemlerini getir
            loans = loanRepository.findByMemberId(memberId);
        }
        
        return loanMapper.toGetAllLoanResponseList(loans);
    }
    
}