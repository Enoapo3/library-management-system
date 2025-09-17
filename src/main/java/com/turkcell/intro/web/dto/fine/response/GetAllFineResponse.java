package com.turkcell.intro.web.dto.fine.response;

/**
 * Tüm cezaları listeleme yanıt DTO'su
 */
public class GetAllFineResponse {
    /**
     * Ceza kimliği
     */
    private int id;
    
    /**
     * Ceza miktarı
     */
    private double amount;
    
    /**
     * Ceza ödeme durumu
     */
    private boolean paid;
    
    /**
     * Üye adı
     */
    private String memberName;
    
    /**
     * Personel adı
     */
    private String staffName;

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

    public String getMemberName() {
        return memberName;
    }

    public void setMemberName(String memberName) {
        this.memberName = memberName;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }
}