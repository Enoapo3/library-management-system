package com.turkcell.intro.web.dto.loan.request;

import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class CreateLoanRequest {

    @NotNull(message = "Üye ID boş olamaz")
    private int memberId;

    @NotNull(message = "Kitap ID boş olamaz")
    private int bookId;

    @NotNull(message = "Ödünç alınma tarihi boş olamaz")
    private Date loanDate;

    // Getter ve Setter metotları

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public void setLoanDate(Date loanDate) {
        this.loanDate = loanDate;
    }
}
