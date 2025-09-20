package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.request.LoginMemberRequest;
import com.turkcell.intro.web.dto.member.request.UpdateMemberRequest;
import com.turkcell.intro.web.dto.member.response.LoginedMemberResponse;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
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

    @GetMapping
    public List<MemberResponse> getAll() {
        return memberService.getAll();
    }

    @PostMapping("login")
    public LoginedMemberResponse login(@RequestBody LoginMemberRequest request){
        return memberService.login(request);
    }

}
