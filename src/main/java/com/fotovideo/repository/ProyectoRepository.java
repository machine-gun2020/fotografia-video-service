package com.fotovideo.repository;

import com.fotovideo.entity.ProyectoFotografia;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class ProyectoRepository implements PanacheRepository<ProyectoFotografia> {
    
    public Optional<ProyectoFotografia> buscarPorId(Long id) {
        return findByIdOptional(id);
    }
    
    public List<ProyectoFotografia> buscarPorEstado(String estado) {
        return find("estado", estado).list();
    }
    
    public List<ProyectoFotografia> buscarPorCliente(String cliente) {
        return find("LOWER(cliente) LIKE LOWER(?1)", "%" + cliente + "%").list();
    }
    
    public List<ProyectoFotografia> buscarPorTipoProyecto(String tipoProyecto) {
        return find("tipoProyecto", tipoProyecto).list();
    }
    
    public List<ProyectoFotografia> buscarProyectosActivos() {
        return find("estado in ('EN_PROCESO', 'PENDIENTE') order by fechaCreacion desc").list();
    }
    
    public boolean existeProyectoConNombre(String nombreProyecto) {
        return find("nombreProyecto", nombreProyecto).count() > 0;
    }
    
    public List<ProyectoFotografia> buscarPorRangoPrecio(Double precioMin, Double precioMax) {
        return find("precioEstimado between ?1 and ?2", precioMin, precioMax).list();
    }
    
    public Long contarProyectosCompletados() {
        return count("estado", "COMPLETADO");
    }

    public List<String> buscarClientesUnicos() {
        return streamAll()
                .map(proyecto -> proyecto.cliente)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}