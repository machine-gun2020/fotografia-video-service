package com.fotovideo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "proyectos_fotografia")
public class ProyectoFotografia extends PanacheEntityBase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_proyectos")
    @SequenceGenerator(name = "seq_proyectos", sequenceName = "seq_proyectos", allocationSize = 1)
    public Long idProyecto;
    
    @Column(name = "nombre_proyecto", nullable = false)
    public String nombreProyecto;
    
    @Column(name = "descripcion")
    public String descripcion;
    
    @Column(name = "cliente", nullable = false)
    public String cliente;
    
    @Column(name = "fecha_creacion")
    public LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_entrega_estimada")
    public LocalDateTime fechaEntregaEstimada;
    
    @Column(name = "estado")
    public String estado;
    
    @Column(name = "tipo_proyecto")
    public String tipoProyecto;
    
    @Column(name = "precio_estimado")
    public Double precioEstimado;
    
    @Column(name = "ubicacion_trabajo")
    public String ubicacionTrabajo;
    
    @Column(name = "notas_creativas")
    public String notasCreativas;
    
    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<SesionTrabajo> sesiones = new ArrayList<>();
    
    @OneToMany(mappedBy = "proyecto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<ArchivoMultimedia> archivos = new ArrayList<>();
}