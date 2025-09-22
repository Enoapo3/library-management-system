package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.member.request.CreateMemberRequest;
import com.turkcell.intro.web.dto.member.response.MemberResponse;
import com.turkcell.intro.web.entity.Member;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MemberMapper {

    MemberMapper INSTANCE = Mappers.getMapper(MemberMapper.class);

    Member createMemberRequestToMember(CreateMemberRequest createMemberRequest);

    @Mapping(target = "memberShip", source = "memberShip")
    MemberResponse memberToMemberResponse(Member member);

    List<MemberResponse> memberListToMemberResponseList(List<Member> members);
}
