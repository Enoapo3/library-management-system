package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.loan.request.CreateLoanRequest;
import com.turkcell.intro.web.dto.loan.response.CreatedLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetAllLoanResponse;
import com.turkcell.intro.web.dto.loan.response.GetLoanByIdResponse;
import com.turkcell.intro.web.entity.Loan;
import com.turkcell.intro.web.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface LoanMapper {

    @Mapping(source = "member.id", target = "memberId")
    @Mapping(source = "book.id", target = "bookId")
    CreatedLoanResponse toCreatedLoanResponse(Loan loan);

    @Mapping(source = "member.id", target = "memberId")
    @Mapping(source = "book.id", target = "bookId")
    GetLoanByIdResponse toGetLoanByIdResponse(Loan loan);

    @Mapping(target = "memberName", source = "loan", qualifiedByName = "getMemberFullName")
    @Mapping(source = "book.title", target = "bookTitle")
    GetAllLoanResponse toGetAllLoanResponse(Loan loan);

    List<GetAllLoanResponse> toGetAllLoanResponseList(List<Loan> loans);

    Loan toLoan(CreateLoanRequest request);
    
    /**
     * Üye adını ve soyadını birleştir
     */
    @Named("getMemberFullName")
    default String getMemberFullName(Loan loan) {
        if (loan.getMember() == null) {
            return "";
        }
        Member member = loan.getMember();
        String firstName = member.getFirstName() != null ? member.getFirstName() : "";
        String lastName = member.getLastName() != null ? member.getLastName() : "";
        return firstName + " " + lastName;
    }
}