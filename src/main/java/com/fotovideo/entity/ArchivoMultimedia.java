package com.fotovideo.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "archivos_multimedia")
public class ArchivoMultimedia extends PanacheEntityBase {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_archivos")
    @SequenceGenerator(name = "seq_archivos", sequenceName = "seq_archivos", allocationSize = 1)
    public Long idArchivo;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_proyecto")
    public ProyectoFotografia proyecto;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_sesion")
    public SesionTrabajo sesion;
    
    @Column(name = "nombre_archivo", nullable = false)
    public String nombreArchivo;
    
    @Column(name = "ruta_almacenamiento", nullable = false)
    public String rutaAlmacenamiento;
    
    @Column(name = "tipo_archivo")
    public String tipoArchivo;
    
    @Column(name = "formato")
    public String formato;
    
    @Column(name = "resolucion")
    public String resolucion;
    
    @Column(name = "tamaño_bytes")
    public Long tamañoBytes;
    
    @Column(name = "fecha_captura")
    public LocalDateTime fechaCaptura;
    
    @Column(name = "lente_utilizado")
    public String lenteUtilizado;
    
    @Column(name = "configuracion")
    public String configuracion;
    
    @Column(name = "metadata_tecnica")
    public String metadataTecnica;
    
    @Column(name = "estado_edicion")
    public String estadoEdicion;
}