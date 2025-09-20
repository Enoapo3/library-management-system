package com.turkcell.intro.web.service;

import com.turkcell.intro.web.core.exception.type.BusinessException;
import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.request.LoginMemberRequest;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.dto.member.response.LoginedMemberResponse;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
import com.turkcell.intro.web.dto.member.response.RegisteredMemberResponse;
import com.turkcell.intro.web.entity.Fine;
import com.turkcell.intro.web.entity.Member;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.mapper.MemberMapper;
import com.turkcell.intro.web.repository.FineRepository;
import com.turkcell.intro.web.repository.MemberRepository;
import com.turkcell.intro.web.rules.MemberBusinessRules;
import jakarta.validation.Valid;
import jdk.jfr.Registered;
import org.apache.juli.logging.Log;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {
    private final MemberRepository memberRepository;
    private final FineRepository fineRepository;
    private final MemberMapper memberMapper;
    private final MemberBusinessRules memberBusinessRules;
    private final PasswordEncoder passwordEncoder;

    public MemberService(MemberRepository memberRepository, FineRepository fineRepository, MemberMapper memberMapper, MemberBusinessRules memberBusinessRules,PasswordEncoder passwordEncoder) {
        this.memberRepository = memberRepository;
        this.fineRepository = fineRepository;
        this.memberBusinessRules = memberBusinessRules;
        this.memberMapper = MemberMapper.INSTANCE;
        this.passwordEncoder = passwordEncoder;
    }

    public MemberResponse add(@Valid CreateMemberRequest createMemberRequest) {
        // email benzersiz mi
        memberBusinessRules.emailShouldBeUnique(createMemberRequest.getEmail());
        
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

    // sorgu parametreleri için
    public List<MemberResponse> getAll(Status status, String email) {
        List<Member> members;
        
        if (status != null && email != null) {
            members = memberRepository.findByStatusAndEmail(status, email);
        } else if (status != null) {
            members = memberRepository.findByStatus(status);
        } else if (email != null) {
            members = memberRepository.findByEmailContaining(email);
        } else {
            members = memberRepository.findAll();
        }
        
        return memberMapper.memberListToMemberResponseList(members);
    }

    public RegisteredMemberResponse register(CreateMemberRequest request){
        // email benzersiz mi
        memberBusinessRules.emailShouldBeUnique(request.getEmail());
        
        Member member = new Member();
        member.setEmail(request.getEmail());
        member.setPassword(passwordEncoder.encode(request.getPassword()));
        memberRepository.save(member);
        RegisteredMemberResponse response = new RegisteredMemberResponse();
        response.setEmail(member.getEmail());
        return response;
    }

    public LoginedMemberResponse login(LoginMemberRequest request){
        Member member = memberRepository.findByEmail(request.getEmail()).orElseThrow(() -> new BusinessException("Wrong email or password."));
        if (!passwordEncoder.matches(request.getPassword(), member.getPassword() ))
            throw new BusinessException("Wrong email or password.");

        LoginedMemberResponse response = new LoginedMemberResponse();
        response.setToken("abc123");
        return response;

    }
    
    // Yeni metot: üye durumunu güncelle
    public void updateMemberStatus(int id, Status status) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(id);
        member.setStatus(status);
        memberRepository.save(member);
    }
    
    // Yeni metot: üyenin cezalarını ödeme durumuna göre getir
    public List<Fine> getMemberFines(int id, Boolean isPaid) {
        memberBusinessRules.memberShouldExistWithGivenId(id);
        
        if (isPaid != null) {
            return fineRepository.findByMemberIdAndPaid(id, isPaid.booleanValue());
        } else {
            return fineRepository.findByMemberId(id);
        }
    }
}