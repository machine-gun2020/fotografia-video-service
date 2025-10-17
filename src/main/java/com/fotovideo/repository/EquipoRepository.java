package com.fotovideo.repository;

import com.fotovideo.entity.EquipoUtilizado;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.List;
import java.util.stream.Collectors;

@ApplicationScoped
public class EquipoRepository implements PanacheRepository<EquipoUtilizado> {
    
    public List<EquipoUtilizado> buscarPorProyecto(Long idProyecto) {
        return find("proyecto.idProyecto", idProyecto).list();
    }
    
    public List<EquipoUtilizado> buscarPorTipoEquipo(String tipoEquipo) {
        return find("tipoEquipo", tipoEquipo).list();
    }
    
    public List<EquipoUtilizado> buscarPorModelo(String modelo) {
        return find("modelo", modelo).list();
    }
    
    public List<EquipoUtilizado> buscarLentesUtilizados() {
        return find("tipoEquipo = 'LENTE' order by fechaUso desc").list();
    }
    
    public List<EquipoUtilizado> buscarEquiposRecientementeUtilizados(int limite) {
        return find("order by fechaUso desc").page(0, limite).list();
    }
    
    // CORRECCIÓN: Método que retorna List<String> en lugar de List<EquipoUtilizado>
    public List<String> buscarModelosUnicos() {
        // Opción 1: Usando stream() y map()
        return streamAll()
            .map(equipo -> equipo.modelo)
            .distinct()
            .sorted()
            .collect(Collectors.toList());
        
        // Opción 2: Usando una query JPQL con SELECT DISTINCT
        // return list("SELECT DISTINCT e.modelo FROM EquipoUtilizado e ORDER BY e.modelo");
    }
    
    // Método adicional mejorado para buscar modelos únicos con conteo
    public List<Object[]> buscarModelosUnicosConConteo() {
        return getEntityManager().createQuery(
            "SELECT e.modelo, COUNT(e) FROM EquipoUtilizado e GROUP BY e.modelo ORDER BY COUNT(e) DESC", 
            Object[].class
        ).getResultList();
    }
    
    // Método específico para buscar lentes anamórficos
    public List<EquipoUtilizado> buscarLentesAnamorphic() {
        return find("tipoEquipo = 'LENTE' AND (LOWER(modelo) LIKE LOWER('%anamorphic%') OR LOWER(modelo) LIKE LOWER('%anamórfico%') OR LOWER(configuracion) LIKE LOWER('%anamorphic%'))").list();
    }
    
    // Método para buscar equipos Sony específicos
    public List<EquipoUtilizado> buscarEquiposSony() {
        return find("LOWER(modelo) LIKE LOWER('%sony%') OR LOWER(configuracion) LIKE LOWER('%sony%')").list();
    }
    
    // Método para buscar por configuración específica de cámara
    public List<EquipoUtilizado> buscarPorConfiguracionCamara(String configuracion) {
        return find("LOWER(configuracion) LIKE LOWER(?1)", "%" + configuracion + "%").list();
    }
}