package com.example.copycombackyefri.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ClienteDTO {
    private Long id;
    private String nombres;
    private String apellidos;
    private String telefono;
    private String direccion;
    private String dni;
    private String ruc;
    private String correo;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
