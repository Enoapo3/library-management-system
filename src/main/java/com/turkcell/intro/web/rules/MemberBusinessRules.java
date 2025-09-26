package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.enums.LoanStatus;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.repository.LoanRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.service.MembershipLevelService;
import org.springframework.stereotype.Component;

@Component
public class MemberBusinessRules {
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;
    private final MembershipLevelService membershipLevelService;

    public MemberBusinessRules(MemberRepository memberRepository, LoanRepository loanRepository, MembershipLevelService membershipLevelService) {
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
        this.membershipLevelService = membershipLevelService;
    }

    public Member memberShouldExistWithGivenId(int id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Member not found!"));
    }

    public void setAttributesIfExist(Member member, UpdateMemberRequest updateMemberRequest) {
        if (!updateMemberRequest.getFirstName().isBlank()) {
            member.setFirstName(updateMemberRequest.getFirstName());
        }

        if (!updateMemberRequest.getLastName().isBlank()) {
            member.setLastName(updateMemberRequest.getLastName());
        }

        if (!updateMemberRequest.getEmail().isBlank()) {
            member.setEmail(updateMemberRequest.getEmail());
        }

        if (!updateMemberRequest.getPhone().isBlank()) {
            member.setPhone(updateMemberRequest.getPhone());
        }

        if (updateMemberRequest.getMembershipLevelId() != 0) {
            member.setMembershipLevel(membershipLevelService.getById(updateMemberRequest.getMembershipLevelId()));
        }
    }
    
    // Email'in benzersiz olma kuralı
    public void emailShouldBeUnique(String email) {
        if (memberRepository.findByEmail(email).isPresent()) {
            throw new BusinessException("Bu email zaten kayıtlı!");
        }
    }
    
    // Üyelik seviyelerine göre kitap kiralama adedi kuralı
    public void checkLoanLimit(Member member) {
        // MembershipLevel bilgisine göre kiralama limitini belirle
        int maxLoans = 3; // Varsayılan olarak STANDARD
        if (member.getMembershipLevel() != null) {
            maxLoans = member.getMembershipLevel().getMaxLoans();
        }
        
        int activeLoans = loanRepository.countByMemberIdAndStatus(member.getId(), LoanStatus.OPEN);
        
        if (activeLoans >= maxLoans) {
            throw new BusinessException("Üyelik seviyenize göre maksimum ödünç alma limitinize ulaştınız. (Maksimum: " + maxLoans + ")");
        }
    }
    
    // Status durumu banned olanlar kitap kiralayamama kuralı
    public void bannedMemberCannotBorrowOrReserve(Member member) {
        if (member.getStatus() == Status.BANNED) {
            throw new BusinessException("Yasaklı olduğunuz için kitap kiralayamaz, rezervasyon yapamazsınız!");
        }
    }
}