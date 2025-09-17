package com.turkcell.intro.web.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "fines", schema = "lb")
public class Fine
{
    /**
     * Ceza kimliği*
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "fine_id")
    private int id;

    /**
     * Ceza miktarı
     */
    @Column(name = "amount")
    private double amount;

    /**
     * Ödeme durumu
     */
    @Column(name = "paid")
    private boolean paid;

    /**
     * Personel ilişkisi
     */
    @ManyToOne
    @JoinColumn(name = "staff")
    private Staff staff;

    /**
     * Üye ilişkisi
     */
    @ManyToOne()
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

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

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public Member getMember() {
        return member;
    }

    public void setMember(Member member) {
        this.member = member;
    }
}