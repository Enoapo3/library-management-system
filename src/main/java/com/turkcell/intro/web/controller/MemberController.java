package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.request.LoginMemberRequest;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.dto.member.response.LoginedMemberResponse;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
import com.turkcell.intro.web.entity.Fine;
import com.turkcell.intro.web.enums.Status;
import com.turkcell.intro.web.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    /**
     * Creates a new member.
     *
     * @param createMemberRequest the request body containing new member details
     * @return a {@link MemberResponse} representing the newly created member
     */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse add(@RequestBody @Valid CreateMemberRequest createMemberRequest) {
        return memberService.add(createMemberRequest);
    }

    /**
     * Updates an existing member.
     *
     * @param updateMemberRequest the request body containing updated member details
     * @return a {@link MemberResponse} representing the updated member
     */
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public MemberResponse update(@RequestBody @Valid UpdateMemberRequest updateMemberRequest) {
        return memberService.update(updateMemberRequest);
    }

    /**
     * Retrieves a member by their ID.
     *
     * @param id the unique identifier of the member
     * @return a {@link MemberResponse} containing member details
     */
    @GetMapping("/{id}")
    public MemberResponse getById(@PathVariable int id) {
        return memberService.getById(id);
    }

    /**
     * Retrieves all members, optionally filtered by status and/or email.
     *
     * @param status optional filter for member {@link Status}
     * @param email  optional filter for email address (partial or full match)
     * @return a list of {@link MemberResponse} objects
     */
    @GetMapping
    public List<MemberResponse> getAll(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) String email) {
        return memberService.getAll(status, email);
    }

    /**
     * Authenticates a member by email and password.
     *
     * @param request the login request containing email and password
     * @return a {@link LoginedMemberResponse} with authentication details
     */
    @PostMapping("login")
    public LoginedMemberResponse login(@RequestBody LoginMemberRequest request){
        return memberService.login(request);
    }

    /**
     * Updates the status of a member (e.g., ACTIVE, BANNED).
     *
     * @param id    the unique identifier of the member
     * @param value the new {@link Status} to assign
     */
    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.OK)
    public void updateMemberStatus(
            @PathVariable int id,
            @RequestParam Status value) {
        memberService.updateMemberStatus(id, value);
    }

    /**
     * Retrieves fines for a given member, optionally filtered by payment status.
     *
     * @param id     the unique identifier of the member
     * @param isPaid optional filter for fine payment status (true for paid, false for unpaid)
     * @return a list of {@link Fine} objects belonging to the member
     */
    @GetMapping("/{id}/fines")
    public List<Fine> getMemberFines(
            @PathVariable int id,
            @RequestParam(required = false) Boolean isPaid) {
        return memberService.getMemberFines(id, isPaid);
    }
}