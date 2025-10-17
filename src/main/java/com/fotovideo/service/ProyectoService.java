package com.fotovideo.service;

import com.fotovideo.entity.ProyectoFotografia;
import com.fotovideo.repository.ProyectoRepository;
import com.fotovideo.repository.ArchivoMultimediaRepository;
import com.fotovideo.repository.VentaRepository;
import com.fotovideo.repository.SesionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProyectoService {
    
    @Inject
    ProyectoRepository proyectoRepository;
    
    @Inject
    ArchivoMultimediaRepository archivoRepository;
    
    @Inject
    VentaRepository ventaRepository;
    
    @Inject
    SesionRepository sesionRepository;
    
    public List<ProyectoFotografia> obtenerTodosProyectos() {
        return proyectoRepository.listAll();
    }
    
    public Optional<ProyectoFotografia> obtenerProyectoPorId(Long id) {
        return proyectoRepository.buscarPorId(id);
    }
    
    public List<ProyectoFotografia> obtenerProyectosPorEstado(String estado) {
        return proyectoRepository.buscarPorEstado(estado);
    }
    
    public List<ProyectoFotografia> obtenerProyectosActivos() {
        return proyectoRepository.buscarProyectosActivos();
    }
    
    public List<ProyectoFotografia> obtenerProyectosPorCliente(String cliente) {
        return proyectoRepository.buscarPorCliente(cliente);
    }
    
    @Transactional
    public ProyectoFotografia crearProyecto(ProyectoFotografia proyecto) {
        if (proyectoRepository.existeProyectoConNombre(proyecto.nombreProyecto)) {
            throw new IllegalArgumentException("Ya existe un proyecto con el nombre: " + proyecto.nombreProyecto);
        }
        
        proyecto.fechaCreacion = LocalDateTime.now();
        proyecto.estado = "EN_PROCESO";
        proyectoRepository.persist(proyecto);
        return proyecto;
    }
    
    @Transactional
    public Optional<ProyectoFotografia> actualizarProyecto(Long id, ProyectoFotografia proyectoActualizado) {
        Optional<ProyectoFotografia> proyectoOpt = proyectoRepository.buscarPorId(id);
        if (proyectoOpt.isPresent()) {
            ProyectoFotografia proyecto = proyectoOpt.get();
            proyecto.nombreProyecto = proyectoActualizado.nombreProyecto;
            proyecto.descripcion = proyectoActualizado.descripcion;
            proyecto.cliente = proyectoActualizado.cliente;
            proyecto.estado = proyectoActualizado.estado;
            proyecto.tipoProyecto = proyectoActualizado.tipoProyecto;
            proyecto.precioEstimado = proyectoActualizado.precioEstimado;
            proyecto.ubicacionTrabajo = proyectoActualizado.ubicacionTrabajo;
            proyecto.notasCreativas = proyectoActualizado.notasCreativas;
            proyecto.fechaEntregaEstimada = proyectoActualizado.fechaEntregaEstimada;
        }
        return proyectoOpt;
    }
    
    @Transactional
    public boolean eliminarProyecto(Long id) {
        return proyectoRepository.deleteById(id);
    }
    
    @Transactional
    public Optional<ProyectoFotografia> completarProyecto(Long id) {
        Optional<ProyectoFotografia> proyectoOpt = proyectoRepository.buscarPorId(id);
        if (proyectoOpt.isPresent()) {
            ProyectoFotografia proyecto = proyectoOpt.get();
            proyecto.estado = "COMPLETADO";
        }
        return proyectoOpt;
    }
    
    public Long obtenerTotalProyectos() {
        return proyectoRepository.count();
    }
    
    public Long obtenerProyectosCompletados() {
        return proyectoRepository.contarProyectosCompletados();
    }
    
    public EstadisticasProyecto obtenerEstadisticas() {
        EstadisticasProyecto stats = new EstadisticasProyecto();
        stats.totalProyectos = proyectoRepository.count();
        stats.proyectosCompletados = proyectoRepository.contarProyectosCompletados();
        stats.proyectosActivos = proyectoRepository.count("estado", "EN_PROCESO");
        stats.ingresosTotales = ventaRepository.calcularIngresosTotales();
        return stats;
    }
    
    public static class EstadisticasProyecto {
        public Long totalProyectos;
        public Long proyectosCompletados;
        public Long proyectosActivos;
        public Double ingresosTotales;
    }
}