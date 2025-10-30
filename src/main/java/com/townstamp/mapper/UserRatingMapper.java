package com.townstamp.mapper;

import com.townstamp.entity.UserRating;
import com.townstamp.entityDTO.UserRatingRequestDTO;
import com.townstamp.entityDTO.UserRatingResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;

@Mapper(componentModel = "spring")
public interface UserRatingMapper {

    // Request DTO → Entity
    @Mapping(source = "ratedUserId", target = "ratedUser.id")
    UserRating toEntity(UserRatingRequestDTO dto);


    // Entity → Response DTO
    @Mapping(source = "ratedUser.id", target = "ratedUserId")
    UserRatingResponseDTO toResponseDto(UserRating entity);

    // List mappings
    List<UserRatingResponseDTO> toResponseDtoList(List<UserRating> entities);
}
