package com.turkcell.intro.web.rules;

import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.repository.MemberRepository;
import org.springframework.stereotype.Component;
import org.webjars.NotFoundException;

@Component
public class MemberBusinessRules {
    private MemberRepository memberRepository;

    public MemberBusinessRules(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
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

}
