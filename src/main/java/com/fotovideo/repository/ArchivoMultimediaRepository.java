package com.fotovideo.repository;

import com.fotovideo.entity.ArchivoMultimedia;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class ArchivoMultimediaRepository implements PanacheRepository<ArchivoMultimedia> {
    
    public List<ArchivoMultimedia> buscarPorProyecto(Long idProyecto) {
        return find("proyecto.idProyecto", idProyecto).list();
    }
    
    public List<ArchivoMultimedia> buscarPorTipoArchivo(String tipoArchivo) {
        return find("tipoArchivo", tipoArchivo).list();
    }
    
    public List<ArchivoMultimedia> buscarPorLente(String lente) {
        return find("lenteUtilizado", lente).list();
    }
    
    public List<ArchivoMultimedia> buscarArchivosSinProcesar() {
        return find("estadoEdicion = 'SIN_PROCESAR'").list();
    }
    
    public List<ArchivoMultimedia> buscarPorResolucion(String resolucion) {
        return find("resolucion", resolucion).list();
    }
    
    public List<ArchivoMultimedia> buscarArchivosGrandes(Long tamañoMinimo) {
        return find("tamañoBytes > ?1", tamañoMinimo).list();
    }
    
    public Long contarArchivosPorProyecto(Long idProyecto) {
        return count("proyecto.idProyecto", idProyecto);
    }
    
    public List<ArchivoMultimedia> buscarPorSesion(Long idSesion) {
        return find("sesion.idSesion", idSesion).list();
    }
    
    public List<ArchivoMultimedia> buscarPorConfiguracionLente(String lente, String configuracion) {
        return find("lenteUtilizado = ?1 and configuracion like ?2", lente, "%" + configuracion + "%").list();
    }

    public List<String> buscarNombresArchivosUnicos() {
        return streamAll()
                .map(archivo -> archivo.nombreArchivo)
                .distinct()
                .collect(Collectors.toList());
    }
}