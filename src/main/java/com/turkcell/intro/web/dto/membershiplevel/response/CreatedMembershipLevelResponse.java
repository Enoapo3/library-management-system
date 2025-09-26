package com.turkcell.intro.web.dto.membershiplevel.response;

public class CreatedMembershipLevelResponse {
    private int id;
    private String name;
    private int maxLoans;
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