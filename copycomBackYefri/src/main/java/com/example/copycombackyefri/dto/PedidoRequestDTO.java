package com.example.copycombackyefri.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class PedidoRequestDTO {
    
    @NotBlank(message = "El número de serie es obligatorio")
    @Size(max = 20, message = "El número de serie no puede tener más de 20 caracteres")
    private String numeroSerie;
    
    private LocalDateTime fechaPedido;
    
    private LocalDateTime fechaEntrega;
    
    @Pattern(regexp = "PENDIENTE|EN_PROCESO|LISTO|ENTREGADO|CANCELADO", 
             message = "El estado debe ser: PENDIENTE, EN_PROCESO, LISTO, ENTREGADO o CANCELADO")
    private String estado;
    
    private String descripcion;
    
    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;
    
    @NotNull(message = "El precio unitario es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio unitario debe ser mayor a 0")
    private BigDecimal precioUnitario;
    
    @DecimalMin(value = "0.0", message = "El descuento no puede ser negativo")
    private BigDecimal descuento;
    
    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;
    
    @NotNull(message = "El ID del trabajador es obligatorio")
    private Long trabajadorId;
}

