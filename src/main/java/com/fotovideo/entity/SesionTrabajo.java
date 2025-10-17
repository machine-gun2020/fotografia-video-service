package com.fotovideo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "sesiones_trabajo")
public class SesionTrabajo extends PanacheEntityBase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_sesiones")
    @SequenceGenerator(name = "seq_sesiones", sequenceName = "seq_sesiones", allocationSize = 1)
    public Long idSesion;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proyecto")
    public ProyectoFotografia proyecto;
    
    @Column(name = "fecha_sesion")
    public LocalDateTime fechaSesion;
    
    @Column(name = "hora_inicio")
    public LocalDateTime horaInicio;
    
    @Column(name = "hora_fin")
    public LocalDateTime horaFin;
    
    @Column(name = "ubicacion")
    public String ubicacion;
    
    @Column(name = "lente_principal")
    public String lentePrincipal;
    
    @Column(name = "configuracion_camara")
    public String configuracionCamara;
    
    @Column(name = "condiciones_luz")
    public String condicionesLuz;
    
    @Column(name = "notas_tecnicas")
    public String notasTecnicas;
    
    @OneToMany(mappedBy = "sesion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    public List<ArchivoMultimedia> archivos = new ArrayList<>();
}