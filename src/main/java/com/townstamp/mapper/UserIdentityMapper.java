package com.townstamp.mapper;

import com.townstamp.entity.UserIdentity;
import com.townstamp.entityDTO.UserIdentityResponseDTO;
import com.townstamp.enums.UserVerificationStatus;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserIdentityMapper {

    @Mapping(source = "entity.user.id", target = "userId")
    @Mapping(source = "entity.user.verificationStatus", target = "verified") // enum → enum mapping
    @Mapping(source = "entity.aadharUrl", target = "aadharUrl")
    @Mapping(source = "entity.faceImageUrl", target = "faceImageUrl")
    @Mapping(source = "entity.voiceRecordingUrl", target = "voiceRecordingUrl")
    UserIdentityResponseDTO toDto(UserIdentity entity);
}
