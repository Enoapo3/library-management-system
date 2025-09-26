package com.turkcell.intro.web.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.turkcell.intro.web.enums.Status;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "members")
public class Member
{
    /**
     * Üye kimliği
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private int id;
    
    /**
     * Üye adı
     */
    @Column(name = "first_name")
    private String firstName;
    
    /**
     * Üye soyadı
     */
    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    @Column(name = "password")
    private String password;

    @Column(name = "phone")
    private String phone;

    // Üyelik seviyesi için yeni ilişki
    @ManyToOne
    @JoinColumn(name = "membershiplevel_id")
    private MembershipLevel membershipLevel;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private Status status;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
    /**
     * Cezalar listesi
     */
    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Fine> fines;

    /**
     * Ödünç almalar listesi
     */
    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Loan> loans;

    /**
     * Rezervasyonlar listesi
     */
    @OneToMany(mappedBy = "member")
    @JsonIgnore
    private List<Reservation> reservations;
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public List<Fine> getFines() {
        return fines;
    }

    public void setFines(List<Fine> fines) {
        this.fines = fines;
    }

    public List<Loan> getLoans() {
        return loans;
    }

    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    public List<Reservation> getReservations() {
        return reservations;
    }

    public void setReservations(List<Reservation> reservations) {
        this.reservations = reservations;
    }

    // Yeni getter ve setter metodları
    public MembershipLevel getMembershipLevel() {
        return membershipLevel;
    }

    public void setMembershipLevel(MembershipLevel membershipLevel) {
        this.membershipLevel = membershipLevel;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    // Aktif kiralama sayısı için metod
    public int getActiveLoansCount() {
        if (loans == null) {
            return 0;
        }
        return (int) loans.stream()
                .filter(loan -> !loan.isReturned())
                .count();
    }
}