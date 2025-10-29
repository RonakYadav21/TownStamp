package com.townstamp.mapper;

import com.townstamp.entity.Signup;
import com.townstamp.entityDTO.PendingUserDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Maps Signup entity → PendingUserDTO (used in OpenAPI response)
 */
@Mapper(componentModel = "spring")
public interface SignupMapper {

    SignupMapper INSTANCE = Mappers.getMapper(SignupMapper.class);

    @Mapping(source = "id", target = "userId")
    @Mapping(source = "mobileNumber", target = "mobileNumber")
    @Mapping(source = "verificationStatus", target = "status")
    PendingUserDTO toPendingUserDto(Signup signup);
}
