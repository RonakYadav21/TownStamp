package com.townstamp.mapper;

import com.townstamp.entity.Signup;
import com.townstamp.entity.TableEntity;
import com.townstamp.entityDTO.TableEntityDTO;
import com.townstamp.entityDTO.TableListEntityDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

@Mapper(componentModel = "spring",uses= {Signup.class})
public interface TableEntityMapper {
    @Mappings({
            @Mapping(source = "createdBy.id", target = "createdById"),  // ✅ map Signup.id → createdById
            @Mapping(target = "memberIds", ignore = true)              // optional if not yet implemented
    })
    TableEntityDTO toDto(TableEntity entity);

    List<TableEntityDTO> toDtoList(List<TableEntity> entities);

    @Mappings({
            @Mapping(source = "createdBy.id", target = "createdById"),  // ✅ map Signup.id → createdById
            @Mapping(target = "memberIds", ignore = true)              // optional if not yet implemented
    })
    TableListEntityDTO tolistDto(TableEntity entity);

    List<TableListEntityDTO> tolistDtoList(List<TableEntity> entities);
}

