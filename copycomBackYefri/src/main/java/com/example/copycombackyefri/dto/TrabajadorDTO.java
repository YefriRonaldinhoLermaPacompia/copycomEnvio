package com.example.copycombackyefri.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class TrabajadorDTO {
    private Long id;
    private String nombres;
    private String apellidos;
    private String dni;
    private String celular;
    private String correo;
    private String cargo;
    private Boolean activo;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
}
