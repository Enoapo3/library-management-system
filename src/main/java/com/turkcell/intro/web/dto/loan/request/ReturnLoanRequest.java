package com.turkcell.intro.web.dto.loan.request;

import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class ReturnLoanRequest {

    @NotNull(message = "Loan ID boş olamaz")
    private int loanId;

    @NotNull(message = "İade tarihi boş olamaz")
    private Date returnDate;

    // Getter ve Setter'lar
    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(Date returnDate) {
        this.returnDate = returnDate;
    }
}
