package com.townstamp.mapper;


import com.townstamp.entity.UserSubscription;
import com.townstamp.entityDTO.UserSubscriptionDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserSubscriptionMapper {

    @Mapping(source = "user.id", target = "userId")
    @Mapping(source = "plan.id", target = "planId")
    UserSubscriptionDTO toDto(UserSubscription userSubscription);

    @Mapping(source = "userId", target = "user.id")
    @Mapping(source = "planId", target = "plan.id")
    UserSubscription toEntity(UserSubscriptionDTO userSubscriptionDTO);

    List<UserSubscriptionDTO> toDto(List<UserSubscription> userSubscriptions);

    List<UserSubscription> toEntity(List<UserSubscriptionDTO> userSubscriptionDTOs);
}

