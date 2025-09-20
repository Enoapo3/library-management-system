package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetAllLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetLoanByIdResponse;
import com.turkcell.intro.web.entity.Loan;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(source = "member.id", target = "memberId")
    @Mapping(source = "book.id", target = "bookId")
    CreatedLoanResponse toCreatedLoanResponse(Loan loan);

    @Mapping(source = "member.id", target = "memberId")
    @Mapping(source = "book.id", target = "bookId")
    GetLoanByIdResponse toGetLoanByIdResponse(Loan loan);

    @Mapping(expression = "java(loan.getMember().getFirstName() + \" \" + loan.getMember().getLastName())", target = "memberName")
    @Mapping(source = "book.title", target = "bookTitle")
    GetAllLoanResponse toGetAllLoanResponse(Loan loan);

    List<GetAllLoanResponse> toGetAllLoanResponseList(List<Loan> loans);

    Loan toLoan(CreateLoanRequest request);
}


