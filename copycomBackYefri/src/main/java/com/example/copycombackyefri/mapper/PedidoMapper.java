package com.example.copycombackyefri.mapper;

import com.example.copycombackyefri.dto.PedidoDTO;
import com.example.copycombackyefri.dto.PedidoRequestDTO;
import com.example.copycombackyefri.entity.PedidoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface PedidoMapper {
    PedidoMapper INSTANCE = Mappers.getMapper(PedidoMapper.class);

    @Mapping(target = "clienteId", expression = "java(entity.getCliente() != null ? entity.getCliente().getId() : null)")
    @Mapping(target = "clienteNombres", expression = "java(entity.getCliente() != null ? entity.getCliente().getNombres() : null)")
    @Mapping(target = "clienteApellidos", expression = "java(entity.getCliente() != null ? entity.getCliente().getApellidos() : null)")
    @Mapping(target = "trabajadorId", expression = "java(entity.getTrabajador() != null ? entity.getTrabajador().getId() : null)")
    @Mapping(target = "trabajadorNombres", expression = "java(entity.getTrabajador() != null ? entity.getTrabajador().getNombres() : null)")
    @Mapping(target = "trabajadorApellidos", expression = "java(entity.getTrabajador() != null ? entity.getTrabajador().getApellidos() : null)")
    PedidoDTO toDto(PedidoEntity entity);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "trabajador", ignore = true)
    @Mapping(target = "envio", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "totalGeneral", ignore = true)
    PedidoEntity toEntity(PedidoRequestDTO dto);
    
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "cliente", ignore = true)
    @Mapping(target = "trabajador", ignore = true)
    @Mapping(target = "envio", ignore = true)
    @Mapping(target = "subtotal", ignore = true)
    @Mapping(target = "totalGeneral", ignore = true)
    void updateEntityFromDto(PedidoRequestDTO dto, @MappingTarget PedidoEntity entity);
}

