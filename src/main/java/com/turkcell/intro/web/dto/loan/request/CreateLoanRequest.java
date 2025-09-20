package com.turkcell.intro.web.dto.loan.request;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class CreateLoanRequest {

    @NotNull(message = "Üye ID boş olamaz")
    private int memberId;

    @NotNull(message = "Kitap ID boş olamaz")
    private int bookId;

    @NotNull(message = "Ödünç alınma tarihi boş olamaz")
    private Date loanDate;
    
    @NotNull(message = "Son teslim tarihi boş olamaz")
    private Date dueDate;

    //boolean ın true olarak dönmesini şart koşar.
    @AssertTrue(message = "Ödünç alınma tarihi, son teslim tarihinden önce olmalıdır")
    public boolean isLoanDateBeforeDueDate() {
        if (loanDate == null || dueDate == null) {
            return true;
        }
        return !loanDate.after(dueDate);
    }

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
    
    public Date getDueDate() {
        return dueDate;
    }
    
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }
}