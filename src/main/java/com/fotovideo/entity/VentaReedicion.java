package com.fotovideo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ventas_reediciones")
public class VentaReedicion extends PanacheEntityBase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_ventas")
    @SequenceGenerator(name = "seq_ventas", sequenceName = "seq_ventas", allocationSize = 1)
    public Long idVenta;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proyecto")
    public ProyectoFotografia proyecto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_archivo")
    public ArchivoMultimedia archivo;
    
    @Column(name = "tipo_venta")
    public String tipoVenta; // VENTA_INICIAL, REIMPRESION, REEDICION, LICENCIA
    
    @Column(name = "fecha_venta")
    public LocalDateTime fechaVenta;
    
    @Column(name = "precio_venta")
    public Double precioVenta;
    
    @Column(name = "tipo_producto")
    public String tipoProducto; // IMPRESION, DIGITAL, VIDEO_EDITADO
    
    @Column(name = "especificaciones_producto")
    public String especificacionesProducto;
    
    @Column(name = "estado_venta")
    public String estadoVenta; // PENDIENTE, COMPLETADA, ENTREGADA, CANCELADA
    
    @Column(name = "cliente")
    public String cliente;
    
    @Column(name = "contacto_cliente")
    public String contactoCliente;
    
    @Column(name = "notas_entrega")
    public String notasEntrega;
}