package com.turkcell.intro.web.dto.loan.request;

import com.turkcell.intro.web.enums.Status;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Kayıp veya hasarlı kitap durumlarını işlemek için istek DTO'su
 */
public class HandleLostOrDamagedBookRequest {
    /**
     * Ödünç işlemi kimliği (boş olamaz)
     */
    @NotNull(message = "Kiralama id gerekli")
    private int loanId;
    
    /**
     * Kitap durumu (LOST veya DAMAGED) (boş olamaz)
     */
    @NotNull(message = "Kitap durukmu gerekli!")
    private Status status;
    
    /**
     * Sabit ceza miktarı (örn: kitap bedeli + işlem ücreti) (boş olamaz, pozitif olmalı)
     */
    @NotNull(message = "Sabit ceza miktarı gerekli")
    @DecimalMin(value = "0.01", message = "Sabit ceza miktarı 0'dan küçük olamaz!")
    private double fixedAmount;
    
    /**
     * Ceza açıklaması (boş olamaz)
     */
    @NotBlank(message = "Ceza açıklaması gerekli!")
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