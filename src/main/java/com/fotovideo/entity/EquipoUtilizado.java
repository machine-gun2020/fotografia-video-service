package com.fotovideo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "equipos_utilizados")
public class EquipoUtilizado extends PanacheEntityBase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_equipos")
    @SequenceGenerator(name = "seq_equipos", sequenceName = "seq_equipos", allocationSize = 1)
    public Long idEquipo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proyecto")
    public ProyectoFotografia proyecto;
    
    @Column(name = "tipo_equipo")
    public String tipoEquipo;
    
    @Column(name = "modelo")
    public String modelo;
    
    @Column(name = "configuracion")
    public String configuracion;
    
    @Column(name = "fecha_uso")
    public LocalDateTime fechaUso;
}