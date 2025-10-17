package com.fotovideo.repository;

import com.fotovideo.entity.VentaReedicion;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class VentaRepository implements PanacheRepository<VentaReedicion> {
    
    public List<VentaReedicion> buscarPorTipoVenta(String tipoVenta) {
        return find("tipoVenta", tipoVenta).list();
    }
    
    public List<VentaReedicion> buscarVentasPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return find("fechaVenta between ?1 and ?2 order by fechaVenta desc", inicio, fin).list();
    }
    
    public List<VentaReedicion> buscarReimpresionesPorArchivo(Long idArchivo) {
        return find("archivo.idArchivo = ?1 and tipoVenta = 'REIMPRESION'", idArchivo).list();
    }
    
    public List<VentaReedicion> buscarReedicionesPorProyecto(Long idProyecto) {
        return find("proyecto.idProyecto = ?1 and tipoVenta = 'REEDICION'", idProyecto).list();
    }
    
    public List<VentaReedicion> buscarPorEstadoVenta(String estadoVenta) {
        return find("estadoVenta", estadoVenta).list();
    }
    
    public List<VentaReedicion> buscarVentasPorCliente(String cliente) {
        return find("LOWER(cliente) LIKE LOWER(?1)", "%" + cliente + "%").list();
    }
    
    public Double calcularIngresosTotales() {
        return find("estadoVenta = 'COMPLETADA'").stream()
            .mapToDouble(v -> v.precioVenta != null ? v.precioVenta : 0.0)
            .sum();
    }
    
    public Double calcularIngresosPorPeriodo(LocalDateTime inicio, LocalDateTime fin) {
        return find("fechaVenta between ?1 and ?2 and estadoVenta = 'COMPLETADA'", inicio, fin)
            .stream()
            .mapToDouble(v -> v.precioVenta != null ? v.precioVenta : 0.0)
            .sum();
    }
    
    public Long contarVentasPorEstado(String estadoVenta) {
        return count("estadoVenta", estadoVenta);
    }
    
    public List<VentaReedicion> buscarVentasRecientes(int limite) {
        return find("order by fechaVenta desc").page(0, limite).list();
    }
}