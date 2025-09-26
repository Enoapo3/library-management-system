package com.turkcell.intro.web.controller;

import com.turkcell.intro.web.dto.membershiplevel.request.CreateMembershipLevelRequest;
import com.turkcell.intro.web.dto.membershiplevel.request.UpdateMembershipLevelRequest;
import com.turkcell.intro.web.dto.membershiplevel.response.CreatedMembershipLevelResponse;
import com.turkcell.intro.web.dto.membershiplevel.response.GetAllMembershipLevelResponse;
import com.turkcell.intro.web.dto.membershiplevel.response.GetByIdMembershipLevelResponse;
import com.turkcell.intro.web.entity.MembershipLevel;
import com.turkcell.intro.web.service.MembershipLevelService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membershiplevels")
@Validated
public class MembershipLevelController {
    
    private final MembershipLevelService membershipLevelService;
    
    public MembershipLevelController(MembershipLevelService membershipLevelService) {
        this.membershipLevelService = membershipLevelService;
    }
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatedMembershipLevelResponse add(@Valid @RequestBody CreateMembershipLevelRequest createMembershipLevelRequest) {
        MembershipLevel membershipLevel = new MembershipLevel();
        membershipLevel.setName(createMembershipLevelRequest.getName());
        membershipLevel.setMaxLoans(createMembershipLevelRequest.getMaxLoans());
        membershipLevel.setLoanDays(createMembershipLevelRequest.getLoanDays());
        
        MembershipLevel createdMembershipLevel = membershipLevelService.add(membershipLevel);
        
        CreatedMembershipLevelResponse response = new CreatedMembershipLevelResponse();
        response.setId(createdMembershipLevel.getId());
        response.setName(createdMembershipLevel.getName());
        response.setMaxLoans(createdMembershipLevel.getMaxLoans());
        response.setLoanDays(createdMembershipLevel.getLoanDays());
        
        return response;
    }
    
    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public GetByIdMembershipLevelResponse update(@Valid @RequestBody UpdateMembershipLevelRequest updateMembershipLevelRequest) {
        MembershipLevel membershipLevel = new MembershipLevel();
        membershipLevel.setId(updateMembershipLevelRequest.getId());
        membershipLevel.setName(updateMembershipLevelRequest.getName());
        membershipLevel.setMaxLoans(updateMembershipLevelRequest.getMaxLoans());
        membershipLevel.setLoanDays(updateMembershipLevelRequest.getLoanDays());
        
        MembershipLevel updatedMembershipLevel = membershipLevelService.update(membershipLevel);
        
        GetByIdMembershipLevelResponse response = new GetByIdMembershipLevelResponse();
        response.setId(updatedMembershipLevel.getId());
        response.setName(updatedMembershipLevel.getName());
        response.setMaxLoans(updatedMembershipLevel.getMaxLoans());
        response.setLoanDays(updatedMembershipLevel.getLoanDays());
        
        return response;
    }
    
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public GetByIdMembershipLevelResponse getById(@PathVariable int id) {
        MembershipLevel membershipLevel = membershipLevelService.getById(id);
        
        GetByIdMembershipLevelResponse response = new GetByIdMembershipLevelResponse();
        response.setId(membershipLevel.getId());
        response.setName(membershipLevel.getName());
        response.setMaxLoans(membershipLevel.getMaxLoans());
        response.setLoanDays(membershipLevel.getLoanDays());
        
        return response;
    }
    
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<GetAllMembershipLevelResponse> getAll() {
        List<MembershipLevel> membershipLevels = membershipLevelService.getAll();
        return membershipLevels.stream()
                .map(membershipLevel -> {
                    GetAllMembershipLevelResponse response = new GetAllMembershipLevelResponse();
                    response.setId(membershipLevel.getId());
                    response.setName(membershipLevel.getName());
                    response.setMaxLoans(membershipLevel.getMaxLoans());
                    response.setLoanDays(membershipLevel.getLoanDays());
                    return response;
                })
                .toList();
    }
    
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        membershipLevelService.delete(id);
    }
}