package com.townstamp.mapper;

import com.townstamp.entity.Signup;
import com.townstamp.entity.TableEntity;
import com.townstamp.entityDTO.TableCreationDTO;
import com.townstamp.entityDTO.TableEntityDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring",uses= {Signup.class})
public interface TableEntityMapper {

    TableEntityDTO toDto(TableEntity entity);

    List<TableEntityDTO> toDtoList(List<TableEntity> entities);
}

