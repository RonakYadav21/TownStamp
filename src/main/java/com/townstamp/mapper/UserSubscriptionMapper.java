package com.townstamp.mapper;


import com.townstamp.entity.UserSubscription;
import com.townstamp.entityDTO.UserSubscriptionDTO;
import com.townstamp.entityDTO.UserSubscriptionResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserSubscriptionMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "plan.id", target = "planId")
    UserSubscriptionResponseDTO toResponseDto(UserSubscription userSubscription);

    // Request DTO -> Entity
    @Mapping(source = "planId", target = "plan.id")
    UserSubscription toEntity(UserSubscriptionDTO userSubscriptionDTO);

    List<UserSubscriptionResponseDTO> toResponseDto(List<UserSubscription> userSubscriptions);
    List<UserSubscription> toEntityList(List<UserSubscriptionDTO> userSubscriptionDTOs);
}

