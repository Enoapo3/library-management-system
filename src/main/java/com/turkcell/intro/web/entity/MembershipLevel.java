package com.turkcell.intro.web.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "membership_levels")
public class MembershipLevel {
    /**
     * Üyelik seviyesi kimliği
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "membershiplevel_id")
    private int id;
    
    /**
     * Üyelik seviyesi adı (STANDARD, GOLD)
     */
    @Column(name = "membershiplevel_name")
    private String name;
    
    /**
     * Maksimum ödünç alınabilecek kitap sayısı
     */
    @Column(name = "max_loans")
    private int maxLoans;
    
    /**
     * Kitabın geri getirilmesi gereken gün sayısı
     */
    @Column(name = "loan_days")
    private int loanDays;
    
    /**
     * Bu üyelik seviyesine sahip üyeler
     */
    @OneToMany(mappedBy = "membershipLevel")
    private List<Member> members;
    
    // Constructors
    public MembershipLevel() {}
    
    public MembershipLevel(String name, int maxLoans, int loanDays) {
        this.name = name;
        this.maxLoans = maxLoans;
        this.loanDays = loanDays;
    }
    
    // Getters and Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getMaxLoans() {
        return maxLoans;
    }
    
    public void setMaxLoans(int maxLoans) {
        this.maxLoans = maxLoans;
    }
    
    public int getLoanDays() {
        return loanDays;
    }
    
    public void setLoanDays(int loanDays) {
        this.loanDays = loanDays;
    }
    
    public List<Member> getMembers() {
        return members;
    }
    
    public void setMembers(List<Member> members) {
        this.members = members;
    }
}