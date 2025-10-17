package com.fotovideo.service;

import com.fotovideo.entity.ArchivoMultimedia;
import com.fotovideo.entity.ProyectoFotografia;
import com.fotovideo.entity.VentaReedicion;
import com.fotovideo.repository.VentaRepository;
import com.fotovideo.repository.ProyectoRepository;
import com.fotovideo.repository.ArchivoMultimediaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class VentaService {
    
    @Inject
    VentaRepository ventaRepository;
    
    @Inject
    ProyectoRepository proyectoRepository;
    
    @Inject
    ArchivoMultimediaRepository archivoRepository;
    
    public List<VentaReedicion> obtenerTodasVentas() {
        return ventaRepository.listAll();
    }
    
    public Optional<VentaReedicion> obtenerVentaPorId(Long id) {
        return ventaRepository.findByIdOptional(id);
    }
    
    public List<VentaReedicion> obtenerVentasPorTipo(String tipoVenta) {
        return ventaRepository.buscarPorTipoVenta(tipoVenta);
    }
    
    public List<VentaReedicion> obtenerVentasRecientes(int limite) {
        return ventaRepository.buscarVentasRecientes(limite);
    }
    
    public List<VentaReedicion> obtenerVentasPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return ventaRepository.buscarVentasPorRangoFechas(inicio, fin);
    }
    
    @Transactional
    public VentaReedicion crearVenta(VentaReedicion venta) {
        venta.fechaVenta = LocalDateTime.now();
        if (venta.estadoVenta == null) {
            venta.estadoVenta = "PENDIENTE";
        }
        ventaRepository.persist(venta);
        return venta;
    }
    
    @Transactional
    public Optional<VentaReedicion> actualizarVenta(Long id, VentaReedicion ventaActualizada) {
        Optional<VentaReedicion> ventaOpt = ventaRepository.findByIdOptional(id);
        if (ventaOpt.isPresent()) {
            VentaReedicion venta = ventaOpt.get();
            venta.tipoVenta = ventaActualizada.tipoVenta;
            venta.precioVenta = ventaActualizada.precioVenta;
            venta.tipoProducto = ventaActualizada.tipoProducto;
            venta.especificacionesProducto = ventaActualizada.especificacionesProducto;
            venta.estadoVenta = ventaActualizada.estadoVenta;
            venta.cliente = ventaActualizada.cliente;
            venta.contactoCliente = ventaActualizada.contactoCliente;
            venta.notasEntrega = ventaActualizada.notasEntrega;
        }
        return ventaOpt;
    }
    
    @Transactional
    public Optional<VentaReedicion> crearReimpresion(Long idArchivo, VentaReedicion venta) {
        Optional<ArchivoMultimedia> archivoOpt = archivoRepository.findByIdOptional(idArchivo);
        if (archivoOpt.isPresent()) {
            ArchivoMultimedia archivo = archivoOpt.get();
            venta.archivo = archivo;
            venta.proyecto = archivo.proyecto;
            venta.tipoVenta = "REIMPRESION";
            venta.fechaVenta = LocalDateTime.now();
            venta.estadoVenta = "PENDIENTE";
            ventaRepository.persist(venta);
            return Optional.of(venta);
        }
        return Optional.empty();
    }
    
    @Transactional
    public Optional<VentaReedicion> crearReedicion(Long idProyecto, VentaReedicion venta) {
        Optional<ProyectoFotografia> proyectoOpt = proyectoRepository.buscarPorId(idProyecto);
        if (proyectoOpt.isPresent()) {
            ProyectoFotografia proyecto = proyectoOpt.get();
            venta.proyecto = proyecto;
            venta.tipoVenta = "REEDICION";
            venta.fechaVenta = LocalDateTime.now();
            venta.estadoVenta = "PENDIENTE";
            ventaRepository.persist(venta);
            return Optional.of(venta);
        }
        return Optional.empty();
    }
    
    @Transactional
    public Optional<VentaReedicion> completarVenta(Long id) {
        Optional<VentaReedicion> ventaOpt = ventaRepository.findByIdOptional(id);
        if (ventaOpt.isPresent()) {
            VentaReedicion venta = ventaOpt.get();
            venta.estadoVenta = "COMPLETADA";
        }
        return ventaOpt;
    }
    
    public Double calcularIngresosTotales() {
        return ventaRepository.calcularIngresosTotales();
    }
    
    public Double calcularIngresosPeriodo(LocalDateTime inicio, LocalDateTime fin) {
        return ventaRepository.calcularIngresosPorPeriodo(inicio, fin);
    }
    
    public List<VentaReedicion> obtenerReimpresionesPorArchivo(Long idArchivo) {
        return ventaRepository.buscarReimpresionesPorArchivo(idArchivo);
    }
    
    public List<VentaReedicion> obtenerReedicionesPorProyecto(Long idProyecto) {
        return ventaRepository.buscarReedicionesPorProyecto(idProyecto);
    }
    
    public EstadisticasVenta obtenerEstadisticasVentas() {
        EstadisticasVenta stats = new EstadisticasVenta();
        stats.totalVentas = ventaRepository.count();
        stats.ventasCompletadas = ventaRepository.contarVentasPorEstado("COMPLETADA");
        stats.ventasPendientes = ventaRepository.contarVentasPorEstado("PENDIENTE");
        stats.ingresosTotales = ventaRepository.calcularIngresosTotales();
        stats.totalReimpresiones = ventaRepository.count("tipoVenta", "REIMPRESION");
        stats.totalReediciones = ventaRepository.count("tipoVenta", "REEDICION");
        return stats;
    }
    
    public static class EstadisticasVenta {
        public Long totalVentas;
        public Long ventasCompletadas;
        public Long ventasPendientes;
        public Double ingresosTotales;
        public Long totalReimpresiones;
        public Long totalReediciones;
    }
}