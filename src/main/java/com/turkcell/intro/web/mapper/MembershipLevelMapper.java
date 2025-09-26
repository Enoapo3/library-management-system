package com.turkcell.intro.web.mapper;

import com.turkcell.intro.web.dto.membershiplevel.request.CreateMembershipLevelRequest;
import com.turkcell.intro.web.dto.membershiplevel.request.UpdateMembershipLevelRequest;
import com.turkcell.intro.web.dto.membershiplevel.response.CreatedMembershipLevelResponse;
import com.turkcell.intro.web.dto.membershiplevel.response.GetAllMembershipLevelResponse;
import com.turkcell.intro.web.dto.membershiplevel.response.GetByIdMembershipLevelResponse;
import com.turkcell.intro.web.entity.MembershipLevel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MembershipLevelMapper {
    
    @Mapping(target = "id", ignore = true)
    MembershipLevel membershipLevelFromCreateRequest(CreateMembershipLevelRequest createMembershipLevelRequest);
    
    MembershipLevel membershipLevelFromUpdateRequest(UpdateMembershipLevelRequest updateMembershipLevelRequest);
    
    CreatedMembershipLevelResponse createdMembershipLevelResponseFromMembershipLevel(MembershipLevel membershipLevel);
    
    GetAllMembershipLevelResponse getAllMembershipLevelResponseFromMembershipLevel(MembershipLevel membershipLevel);
    
    GetByIdMembershipLevelResponse getByIdMembershipLevelResponseFromMembershipLevel(MembershipLevel membershipLevel);
    
    List<GetAllMembershipLevelResponse> getAllMembershipLevelResponseListFromMembershipLevelList(List<MembershipLevel> membershipLevels);
}