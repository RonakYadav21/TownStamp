package com.townstamp.mapper;


import com.townstamp.entity.SubscriptionPlan;
import com.townstamp.entityDTO.SubscriptionPlanDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface SubscriptionPlanMapper {
    SubscriptionPlanDTO toDto(SubscriptionPlan subscriptionPlan);

    SubscriptionPlan toEntity(SubscriptionPlanDTO subscriptionPlanDTO);

    List<SubscriptionPlanDTO> toDto(List<SubscriptionPlan> subscriptionPlans);

    List<SubscriptionPlan> toEntity(List<SubscriptionPlan> subscriptionPlans);

}
