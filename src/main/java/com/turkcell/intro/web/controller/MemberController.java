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

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MemberResponse add(@RequestBody @Valid CreateMemberRequest createMemberRequest) {
        return memberService.add(createMemberRequest);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public MemberResponse update(@RequestBody @Valid UpdateMemberRequest updateMemberRequest) {
        return memberService.update(updateMemberRequest);
    }

    @GetMapping("/{id}")
    public MemberResponse getById(@PathVariable int id) {
        return memberService.getById(id);
    }

    //sorgu parametreleri için
    @GetMapping
    public List<MemberResponse> getAll(
            @RequestParam(required = false) Status status,
            @RequestParam(required = false) String email) {
        return memberService.getAll(status, email);
    }

    @PostMapping("login")
    public LoginedMemberResponse login(@RequestBody LoginMemberRequest request){
        return memberService.login(request);
    }

    // Yeni endpoint: PATCH /api/members/{id}/status?value=BANNED
    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.OK)
    public void updateMemberStatus(
            @PathVariable int id,
            @RequestParam Status value) {
        memberService.updateMemberStatus(id, value);
    }

    // Yeni endpoint: GET /api/members/{id}/fines?isPaid=false
    @GetMapping("/{id}/fines")
    public List<Fine> getMemberFines(
            @PathVariable int id,
            @RequestParam(required = false) Boolean isPaid) {
        return memberService.getMemberFines(id, isPaid);
    }
}