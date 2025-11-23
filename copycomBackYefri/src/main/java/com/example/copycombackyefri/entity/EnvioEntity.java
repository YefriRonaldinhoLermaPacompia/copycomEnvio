package com.example.copycombackyefri.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "envio")
public class EnvioEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEnvio;
    
    @Column(nullable = false, length = 100)
    private String departamento;
    
    @Column(nullable = false, length = 100)
    private String provincia;
    
    @Column(nullable = false, length = 100)
    private String distrito;
    
    @Column(nullable = false, length = 255)
    private String direccion;
    
    @Column(length = 255)
    private String referencia;
    
    @Column(nullable = false, length = 50)
    private String estado; // PREPARANDO, EN_TRANSITO, ENTREGADO, FALLIDO, RETRASADO
    
    @Column(length = 50)
    private String empresaEnvio;
    
    @Column(length = 50)
    private String codigoSeguimiento;
    
    @Column
    private LocalDateTime fechaEnvio;
    
    @Column
    private LocalDateTime fechaEntregaEstimada;
    
    @Column
    private LocalDateTime fechaEntregaReal;
    
    @Column(columnDefinition = "TEXT")
    private String observaciones;
    
    // Relación uno a uno con Pedido
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_pedido", nullable = false)
    private PedidoEntity pedido;
    
    // Relación muchos a uno con Trabajador (repartidor)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_trabajador_repartidor")
    private TrabajadorEntity repartidor;

    // Método para actualizar el estado del envío
    public void actualizarEstado(String nuevoEstado, String observaciones) {
        this.estado = nuevoEstado;
        this.observaciones = (this.observaciones == null ? "" : this.observaciones + "\n") + 
                           LocalDateTime.now() + 
                           " - Estado actualizado a: " + nuevoEstado + 
                           (observaciones != null ? "\n" + observaciones : "");
        
        if ("ENTREGADO".equals(nuevoEstado)) {
            this.fechaEntregaReal = LocalDateTime.now();
        }
    }
}
