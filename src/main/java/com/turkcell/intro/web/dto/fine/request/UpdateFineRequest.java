package com.turkcell.intro.web.dto.fine.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Ceza güncelleme istek DTO'su
 */
public class UpdateFineRequest {
    /**
     * Ceza kimliği (boş olamaz)
     */
    @NotNull
    private int id;
    
    /**
     * Ceza miktarı (boş olamaz, pozitif olmalı)
     */
    @NotNull
    @Positive
    private double amount;
    
    /**
     * Ceza ödeme durumu (boş olamaz)
     */
    @NotNull
    private boolean paid;
    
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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public boolean isPaid() {
        return paid;
    }

    public void setPaid(boolean paid) {
        this.paid = paid;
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