package com.turkcell.intro.web.service;

import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.mapper.MemberMapper;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final MemberMapper memberMapper;
    private final MemberBusinessRules memberBusinessRules;

    public MemberService(MemberRepository memberRepository, MemberMapper memberMapper, MemberBusinessRules memberBusinessRules) {
        this.memberRepository = memberRepository;
        this.memberBusinessRules = memberBusinessRules;
        this.memberMapper = MemberMapper.INSTANCE;
    }

    public MemberResponse add(@Valid CreateMemberRequest createMemberRequest) {
        Member member = memberMapper.createMemberRequestToMember(createMemberRequest);
        member = memberRepository.save(member);

        return memberMapper.memberToMemberResponse(member);
    }

    public MemberResponse update(@Valid UpdateMemberRequest updateMemberRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateMemberRequest.getId());
        memberBusinessRules.setAttributesIfExist(member, updateMemberRequest);
        member = memberRepository.save(member);
        return memberMapper.memberToMemberResponse(member);
    }

    public MemberResponse getById(int id) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(id);
        return memberMapper.memberToMemberResponse(member);
    }

    public List<MemberResponse> getAll() {
        List<Member> members = memberRepository.findAll();
        return memberMapper.memberListToMemberResponseList(members);
    }
}
