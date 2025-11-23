package com.example.copycombackyefri.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PedidoDTO {
    private Long id;
    private String numeroSerie;
    private LocalDateTime fechaPedido;
    private LocalDateTime fechaEntrega;
    private String estado;
    private String descripcion;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal descuento;
    private BigDecimal subtotal;
    private BigDecimal totalGeneral;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;
    
    // IDs de las relaciones
    private Long clienteId;
    private String clienteNombres;
    private String clienteApellidos;
    
    private Long trabajadorId;
    private String trabajadorNombres;
    private String trabajadorApellidos;
}

