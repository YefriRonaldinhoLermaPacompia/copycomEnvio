package com.example.copycombackyefri.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "pedidos")
public class PedidoEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, length = 20, unique = true)
    private String numeroSerie;
    
    @Column(nullable = false)
    private LocalDateTime fechaPedido;
    
    private LocalDateTime fechaEntrega;
    
    @Column(nullable = false, length = 50)
    private String estado; // PENDIENTE, EN_PROCESO, LISTO, ENTREGADO, CANCELADO
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(nullable = false)
    private Integer cantidad;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal precioUnitario;
    
    @Column(columnDefinition = "DECIMAL(10,2) DEFAULT 0.00")
    private BigDecimal descuento;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal subtotal;
    
    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal totalGeneral;
    
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;
    
    // Relaciones
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trabajador_id", nullable = false)
    private TrabajadorEntity trabajador;
    
    @OneToOne(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private EnvioEntity envio;
    
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaModificacion = LocalDateTime.now();
        if (this.estado == null) {
            this.estado = "PENDIENTE";
        }
        if (this.descuento == null) {
            this.descuento = BigDecimal.ZERO;
        }
        calcularSubtotal();
    }
    
    @PreUpdate
    protected void onUpdate() {
        fechaModificacion = LocalDateTime.now();
        calcularSubtotal();
    }
    
    public void calcularSubtotal() {
        if (this.precioUnitario == null) {
            this.precioUnitario = BigDecimal.ZERO;
        }
        if (this.cantidad == null) {
            this.cantidad = 0;
        }
        if (this.descuento == null) {
            this.descuento = BigDecimal.ZERO;
        }
        
        this.subtotal = this.precioUnitario
            .multiply(BigDecimal.valueOf(this.cantidad))
            .subtract(this.descuento);
        this.totalGeneral = this.subtotal;
    }
}