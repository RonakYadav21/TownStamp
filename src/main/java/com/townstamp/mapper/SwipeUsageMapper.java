package com.townstamp.mapper;


import com.townstamp.entityDTO.SwipeUsageResponse;
import com.townstamp.entityDTO.SwipesUsageResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

/**
 * Mapper to convert between SwipeUsageResponse and SwipesUsageResponseDTO.
 */
@Mapper(componentModel = "spring")
public interface SwipeUsageMapper {

    SwipeUsageMapper INSTANCE = Mappers.getMapper(SwipeUsageMapper.class);

    @Mapping(source = "remainingRightSwipes", target = "rightSwipes")
    @Mapping(source = "remainingLeftSwipes", target = "leftSwipes")
    // You can adjust this based on your business logic — for example,
    // if "tableCreations" is fixed or comes from another source, set a default:
    @Mapping(target = "tableCreations", constant = "0")
    SwipesUsageResponseDTO toSwipesUsageResponseDTO(SwipeUsageResponse swipeUsageResponse);
}
