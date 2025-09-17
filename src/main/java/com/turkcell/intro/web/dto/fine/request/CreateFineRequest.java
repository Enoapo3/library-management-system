package com.turkcell.intro.web.dto.fine.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Ceza oluşturma istek DTO'su
 */
public class CreateFineRequest {
    /**
     * Ceza miktarı (boş olamaz, pozitif olmalı)
     */
    @NotNull
    @Positive
    private double amount;
    
    /**
     * Üye kimliği (boş olamaz)
     */
    @NotNull
    private int memberId;
    
    /**
     * Personel adı (boş olamaz)
     */
    @NotNull
    private String staffFirstName;
    
    /**
     * Personel soyadı (boş olamaz)
     */
    @NotNull
    private String staffLastName;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getMemberId() {
        return memberId;
    }

    public void setMemberId(int memberId) {
        this.memberId = memberId;
    }

    public String getStaffFirstName() {
        return staffFirstName;
    }

    public void setStaffFirstName(String staffFirstName) {
        this.staffFirstName = staffFirstName;
    }

    public String getStaffLastName() {
        return staffLastName;
    }

    public void setStaffLastName(String staffLastName) {
        this.staffLastName = staffLastName;
    }
}