package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Bu sınıf bir REST Controller'dır
@RequestMapping("/api/loans") // Tüm endpoint'ler /api/loans ile başlar
public class LoanController {

    private final LoanService loanService;

    // Constructor injection
    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // Yeni ödünç oluşturma endpoint'i
    @PostMapping
    public ResponseEntity<CreatedLoanResponse> createLoan(@RequestBody @Valid CreateLoanRequest request) {
        CreatedLoanResponse response = loanService.createLoan(request); // Servis üzerinden loan oluştur
        return ResponseEntity.ok(response); // 200 OK + response
    }

    // 🔜 ReturnLoan işlemi eklenirse buraya POST /return gibi yeni metotlar gelir.
}
