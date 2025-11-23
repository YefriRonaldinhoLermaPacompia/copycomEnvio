package com.example.copycombackyefri.mapper;

import com.example.copycombackyefri.dto.ClienteDTO;
import com.example.copycombackyefri.dto.ClienteRequestDTO;
import com.example.copycombackyefri.entity.ClienteEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Mapper(componentModel = "spring")
public interface ClienteMapper {
    ClienteMapper INSTANCE = Mappers.getMapper(ClienteMapper.class);

    @Mapping(target = "fechaCreacion", expression = "java(dateToLocalDateTime(entity.getFechaCreacion()))")
    @Mapping(target = "fechaModificacion", expression = "java(dateToLocalDateTime(entity.getFechaModificacion()))")
    ClienteDTO toDto(ClienteEntity entity);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    ClienteEntity toEntity(ClienteRequestDTO dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    void updateEntityFromDto(ClienteRequestDTO dto, @MappingTarget ClienteEntity entity);

    default LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return Instant.ofEpochMilli(date.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}
