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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer for managing {@link Member} entities.
 */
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

    /**
     * Adds a new member to the system.
     *
     * @param createMemberRequest the request containing member details
     * @return a {@link MemberResponse} representing the newly created member
     */
    public MemberResponse add(@Valid CreateMemberRequest createMemberRequest) {
        // email benzersiz mi
        memberBusinessRules.emailShouldBeUnique(createMemberRequest.getEmail());
        
        Member member = memberMapper.createMemberRequestToMember(createMemberRequest);
        member = memberRepository.save(member);

        return memberMapper.memberToMemberResponse(member);
    }

    /**
     * Updates an existing member.
     *
     * @param updateMemberRequest the request containing updated member details
     * @return a {@link MemberResponse} representing the updated member
     */
    public MemberResponse update(@Valid UpdateMemberRequest updateMemberRequest) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(updateMemberRequest.getId());
        memberBusinessRules.setAttributesIfExist(member, updateMemberRequest);
        member = memberRepository.save(member);
        return memberMapper.memberToMemberResponse(member);
    }

    /**
     * Retrieves a member by their ID.
     *
     * @param id the unique identifier of the member
     * @return a {@link MemberResponse} representing the found member
     */
    public MemberResponse getById(int id) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(id);
        return memberMapper.memberToMemberResponse(member);
    }

    /**
     * Retrieves all members filtered by status and/or email.
     *
     * @param status the status filter (nullable)
     * @param email a part or full email address filter (nullable)
     * @return a list of {@link MemberResponse} objects
     */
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

    /**
     * Registers a new member.
     *
     * @param request the request containing registration details
     * @return a {@link RegisteredMemberResponse} containing the registered member's details
     */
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

    /**
     * Authenticates a member with email and password.
     *
     * @param request the login request containing email and password
     * @return a {@link LoginedMemberResponse} containing authentication details
     */
    public LoginedMemberResponse login(LoginMemberRequest request){
        Member member = memberRepository.findByEmail(request.getEmail()).orElseThrow(() -> new BusinessException("Wrong email or password."));
        if (!passwordEncoder.matches(request.getPassword(), member.getPassword() ))
            throw new BusinessException("Wrong email or password.");

        LoginedMemberResponse response = new LoginedMemberResponse();
        response.setToken("abc123");
        return response;

    }

    /**
     * Updates the status of a member.
     *
     * @param id the unique identifier of the member
     * @param status the new status to set
     */
    public void updateMemberStatus(int id, Status status) {
        Member member = memberBusinessRules.memberShouldExistWithGivenId(id);
        member.setStatus(status);
        memberRepository.save(member);
    }

    /**
     * Retrieves fines of a member filtered by payment status.
     *
     * @param id the unique identifier of the member
     * @param isPaid the payment status filter (nullable)
     * @return a list of {@link Fine} objects belonging to the member
     */
    public List<Fine> getMemberFines(int id, Boolean isPaid) {
        memberBusinessRules.memberShouldExistWithGivenId(id);
        
        if (isPaid != null) {
            return fineRepository.findByMemberIdAndPaid(id, isPaid.booleanValue());
        } else {
            return fineRepository.findByMemberId(id);
        }
    }
}