package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.enums.LoanStatus;
import com.turkcell.intro.web.enums.Membership;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.repository.LoanRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import org.springframework.stereotype.Component;
import org.webjars.NotFoundException;

@Component
public class MemberBusinessRules {
    private final MemberRepository memberRepository;
    private final LoanRepository loanRepository;

    public MemberBusinessRules(MemberRepository memberRepository, LoanRepository loanRepository) {
        this.memberRepository = memberRepository;
        this.loanRepository = loanRepository;
    }

    public Member memberShouldExistWithGivenId(int id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Member not found!"));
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

        if (updateMemberRequest.getMembership() != null) {
            member.setMemberShip(updateMemberRequest.getMembership());
        }
    }
    
    // Email'in benzersiz olma kuralı
    public void emailShouldBeUnique(String email) {
        if (memberRepository.findByEmail(email).isPresent()) {
            throw new BusinessException("Bu email zaten kayıtlı!");
        }
    }
    
    // Üyelik seviyelerine göre kitap kiralama adedi kuralı gold ise 5 adet standart ise 3 adet
    public void checkLoanLimit(Member member) {
        int maxLoans = (member.getMemberShip() == Membership.GOLD) ? 5 : 3;
        int activeLoans = loanRepository.countByMemberIdAndStatus(member.getId(), LoanStatus.OPEN);
        
        if (activeLoans >= maxLoans) {
            throw new BusinessException("Üyelik seviyenize göre maksimum ödünç alma limitinize ulaştınız. (GOLD: 5, STANDARD: 3)");
        }
    }
    
    // Status durumu banned olanlar kitap kiralayamama kuralı
    public void bannedMemberCannotBorrowOrReserve(Member member) {
        if (member.getStatus() == Status.BANNED) {
            throw new BusinessException("Yasaklı olduğunuz için kitap kiralayamaz, rezervasyon yapamazsınız!");
        }
    }
}