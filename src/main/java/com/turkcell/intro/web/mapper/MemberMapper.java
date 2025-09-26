package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.entity.MembershipLevel;
import com.turkcell.intro.web.service.MembershipLevelService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class MemberMapper {
    
    private final MembershipLevelService membershipLevelService;
    
    public MemberMapper(MembershipLevelService membershipLevelService) {
        this.membershipLevelService = membershipLevelService;
    }
    
    public Member createMemberRequestToMember(CreateMemberRequest createMemberRequest) {
        if (createMemberRequest == null) {
            return null;
        }
        
        Member member = new Member();
        member.setFirstName(createMemberRequest.getFirstName());
        member.setLastName(createMemberRequest.getLastName());
        member.setEmail(createMemberRequest.getEmail());
        member.setPassword(createMemberRequest.getPassword());
        member.setPhone(createMemberRequest.getPhone());
        
        // MembershipLevel entity'sini bul ve ata
        MembershipLevel membershipLevel = membershipLevelService.getById(createMemberRequest.getMembershipLevelId());
        member.setMembershipLevel(membershipLevel);
        
        return member;
    }
    
    public Member updateMemberRequestToMember(UpdateMemberRequest updateMemberRequest) {
        if (updateMemberRequest == null) {
            return null;
        }
        
        Member member = new Member();
        member.setId(updateMemberRequest.getId());
        member.setFirstName(updateMemberRequest.getFirstName());
        member.setLastName(updateMemberRequest.getLastName());
        member.setEmail(updateMemberRequest.getEmail());
        member.setPhone(updateMemberRequest.getPhone());
        
        // MembershipLevel entity'sini bul ve ata
        MembershipLevel membershipLevel = membershipLevelService.getById(updateMemberRequest.getMembershipLevelId());
        member.setMembershipLevel(membershipLevel);
        
        return member;
    }
    
    public MemberResponse memberToMemberResponse(Member member) {
        if (member == null) {
            return null;
        }
        
        MemberResponse response = new MemberResponse();
        response.setId(member.getId());
        response.setFirstName(member.getFirstName());
        response.setLastName(member.getLastName());
        response.setEmail(member.getEmail());
        response.setPhone(member.getPhone());
        
        // MembershipLevel bilgisini ekle
        if (member.getMembershipLevel() != null) {
            response.setMembershipLevelId(member.getMembershipLevel().getId());
        }
        
        return response;
    }
    
    public List<MemberResponse> memberListToMemberResponseList(List<Member> members) {
        if (members == null) {
            return null;
        }
        
        return members.stream()
                .map(this::memberToMemberResponse)
                .collect(Collectors.toList());
    }
}