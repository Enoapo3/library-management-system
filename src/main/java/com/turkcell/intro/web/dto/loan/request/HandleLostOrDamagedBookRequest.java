package com.turkcell.intro.web.dto.loan.request;

import com.turkcell.intro.web.enums.Status;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Kayıp veya hasarlı kitap durumlarını işlemek için istek DTO'su
 */
public class HandleLostOrDamagedBookRequest {
    /**
     * Ödünç işlemi kimliği (boş olamaz)
     */
    @NotNull
    private int loanId;
    
    /**
     * Kitap durumu (LOST veya DAMAGED) (boş olamaz)
     */
    @NotNull
    private Status status;
    
    /**
     * Sabit ceza miktarı (örn: kitap bedeli + işlem ücreti) (boş olamaz, pozitif olmalı)
     */
    @NotNull
    @Positive
    private double fixedAmount;
    
    /**
     * Ceza açıklaması (boş olamaz)
     */
    @NotNull
    private String description;

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public double getFixedAmount() {
        return fixedAmount;
    }

    public void setFixedAmount(double fixedAmount) {
        this.fixedAmount = fixedAmount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}