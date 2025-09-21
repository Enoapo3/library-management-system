package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.request.HandleLostOrDamagedBookRequest;
import com.turkcell.intro.web.dto.loan.request.ReturnLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetAllLoanResponse;
import com.turkcell.intro.web.enums.LoanStatus;
import com.turkcell.intro.web.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    // Constructor injection
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    /**
     * Creates a new loan for a member and book.
     *
     * @param request the request body containing loan creation details
     * @return a {@link ResponseEntity} containing {@link CreatedLoanResponse} with loan details
     */
    @PostMapping
    public ResponseEntity<CreatedLoanResponse> createLoan(@RequestBody @Valid CreateLoanRequest request) {
        CreatedLoanResponse response = loanService.createLoan(request); // Servis üzerinden loan oluştur
        return ResponseEntity.ok(response); // 200 OK + response
    }

    /**
     * Processes the return of a loan.
     *
     * @param request the request body containing return details
     * @return a {@link ResponseEntity} with HTTP 200 OK on success
     */
    @PostMapping("/return")
    public ResponseEntity<Void> returnLoan(@RequestBody @Valid ReturnLoanRequest request) {
        loanService.returnLoan(request);
        return ResponseEntity.ok().build();
    }

    /**
     * Handles cases where a loaned book is lost or damaged.
     * <p>
     * Endpoint: {@code POST /api/loans/handle-lost-or-damaged}
     *
     * @param request the request body containing loan ID, status, fine amount, and description
     * @return a {@link ResponseEntity} with HTTP 200 OK on success
     */
    @PostMapping("/handle-lost-or-damaged")
    public ResponseEntity<Void> handleLostOrDamagedBook(@RequestBody @Valid HandleLostOrDamagedBookRequest request) {
        loanService.handleLostOrDamagedBook(
            request.getLoanId(), 
            request.getStatus(), 
            request.getFixedAmount(), 
            request.getDescription()
        );
        return ResponseEntity.ok().build();
    }
    
    // Üyeye ait ödünç işlemleri (isteğe bağlı olarak duruma göre filtreleme)
    @GetMapping("/members/{memberId}")
    public ResponseEntity<List<GetAllLoanResponse>> getLoansByMemberId(
            @PathVariable int memberId,
            @RequestParam(required = false) LoanStatus status) {
        List<GetAllLoanResponse> loans = loanService.getLoansByMemberId(memberId, status);
        return ResponseEntity.ok(loans);
    }
}