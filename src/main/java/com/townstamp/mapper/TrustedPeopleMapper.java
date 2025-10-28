package com.townstamp.mapper;

import com.townstamp.entity.TrustedPeople;
import com.townstamp.entityDTO.TrustedPeopleRequestDTO;
import com.townstamp.entityDTO.TrustedPeopleResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface TrustedPeopleMapper {

    // Request DTO -> Entity
    @Mapping(source = "relation", target = "relation")
    TrustedPeople toEntity(TrustedPeopleRequestDTO dto);

    // Entity -> Response DTO
    @Mapping(source = "user.id", target = "userId")
    TrustedPeopleResponseDTO toResponseDto(TrustedPeople entity);

    // List mappings
    List<TrustedPeopleResponseDTO> toResponseDtoList(List<TrustedPeople> entityList);
    List<TrustedPeople> toEntityList(List<TrustedPeopleRequestDTO> dtoList);
}
