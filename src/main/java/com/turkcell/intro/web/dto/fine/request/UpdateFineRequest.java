package com.turkcell.intro.web.dto.fine.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Ceza güncelleme istek DTO'su
 */
public class UpdateFineRequest {
    /**
     * Ceza kimliği (boş olamaz)
     */
    @NotNull(message = "Fine ID is required")
    private int id;
    
    /**
     * Ceza miktarı (boş olamaz, pozitif olmalı)
     */
    @NotNull(message = "Ceza miktarı gerekli")
    @DecimalMin(value = "0.01", message = "Ceza miktarı 0'dan büyük olmalıdır.")
    private double amount;
    
    /**
     * Ceza ödeme durumu (boş olamaz)
     */
    @NotNull(message = "Ceza ödeme durumu boş olamaz!")
    private boolean paid;
    
    /**
     * Üye kimliği (boş olamaz)
     */
    @NotNull(message = "Üye id gerekli!")
    private int memberId;
    
    /**
     * Personel adı (boş olamaz)
     */
    @NotBlank(message = "Personel ismi gerekli!")
    private String staffFirstName;
    
    /**
     * Personel soyadı (boş olamaz)
     */
    @NotBlank(message = "Personel soy ismi gerekli!")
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