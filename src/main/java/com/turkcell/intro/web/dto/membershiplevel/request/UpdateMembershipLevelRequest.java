package com.turkcell.intro.web.dto.membershiplevel.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class UpdateMembershipLevelRequest {
    private int id;
    
    @NotBlank(message = "Üyelik seviyesi adı boş olamaz!")
    private String name;
    
    @Positive(message = "Maksimum ödünç sayısı pozitif bir değer olmalıdır!")
    private int maxLoans;
    
    @Positive(message = "Ödünç alma süresi pozitif bir değer olmalıdır!")
    private int loanDays;
    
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
}