package com.example.copycombackyefri.mapper;

import com.example.copycombackyefri.dto.TrabajadorDTO;
import com.example.copycombackyefri.dto.TrabajadorRequestDTO;
import com.example.copycombackyefri.entity.TrabajadorEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

@Mapper(componentModel = "spring")
public interface TrabajadorMapper {
    TrabajadorMapper INSTANCE = Mappers.getMapper(TrabajadorMapper.class);

    @Mapping(target = "fechaCreacion", expression = "java(dateToLocalDateTime(entity.getFechaCreacion()))")
    @Mapping(target = "fechaModificacion", expression = "java(dateToLocalDateTime(entity.getFechaModificacion()))")
    TrabajadorDTO toDto(TrabajadorEntity entity);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "pedidosAtendidos", ignore = true)
    TrabajadorEntity toEntity(TrabajadorRequestDTO dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "pedidosAtendidos", ignore = true)
    void updateEntityFromDto(TrabajadorRequestDTO dto, @MappingTarget TrabajadorEntity entity);

    default LocalDateTime dateToLocalDateTime(Date date) {
        if (date == null) {
            return null;
        }
        return Instant.ofEpochMilli(date.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
}

