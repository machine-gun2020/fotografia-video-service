package com.fotovideo.service;

import com.fotovideo.entity.EquipoUtilizado;
import com.fotovideo.repository.EquipoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@ApplicationScoped
public class EquipoService {
    
    @Inject
    EquipoRepository equipoRepository;
    
    public List<EquipoUtilizado> obtenerTodosEquipos() {
        return equipoRepository.listAll();
    }
    
    public Optional<EquipoUtilizado> obtenerEquipoPorId(Long id) {
        return equipoRepository.findByIdOptional(id);
    }
    
    public List<EquipoUtilizado> obtenerEquiposPorProyecto(Long idProyecto) {
        return equipoRepository.buscarPorProyecto(idProyecto);
    }
    
    public List<EquipoUtilizado> obtenerLentesUtilizados() {
        return equipoRepository.buscarLentesUtilizados();
    }
    
    public List<EquipoUtilizado> obtenerEquiposRecientes(int limite) {
        return equipoRepository.buscarEquiposRecientementeUtilizados(limite);
    }
    
    // CORRECCIÓN: Ahora retorna List<String> correctamente
    public List<String> obtenerModelosUnicos() {
        return equipoRepository.buscarModelosUnicos();
    }
    
    public List<EquipoUtilizado> obtenerLentesAnamorphic() {
        return equipoRepository.buscarLentesAnamorphic();
    }
    
    public List<EquipoUtilizado> obtenerEquiposSony() {
        return equipoRepository.buscarEquiposSony();
    }
    
    @Transactional
    public EquipoUtilizado registrarUsoEquipo(EquipoUtilizado equipo) {
        equipo.fechaUso = LocalDateTime.now();
        equipoRepository.persist(equipo);
        return equipo;
    }
    
    @Transactional
    public Optional<EquipoUtilizado> actualizarEquipo(Long id, EquipoUtilizado equipoActualizado) {
        Optional<EquipoUtilizado> equipoOpt = equipoRepository.findByIdOptional(id);
        if (equipoOpt.isPresent()) {
            EquipoUtilizado equipo = equipoOpt.get();
            equipo.tipoEquipo = equipoActualizado.tipoEquipo;
            equipo.modelo = equipoActualizado.modelo;
            equipo.configuracion = equipoActualizado.configuracion;
            equipo.fechaUso = equipoActualizado.fechaUso;
        }
        return equipoOpt;
    }
    
    @Transactional
    public boolean eliminarEquipo(Long id) {
        return equipoRepository.deleteById(id);
    }
    
    // Método para obtener estadísticas de equipos
    public EstadisticasEquipo obtenerEstadisticasEquipos() {
        EstadisticasEquipo stats = new EstadisticasEquipo();
        stats.totalEquipos = equipoRepository.count();
        stats.totalLentes = equipoRepository.count("tipoEquipo", "LENTE");
        stats.modelosUnicos = equipoRepository.buscarModelosUnicos().size();
        stats.lentesAnamorphic = equipoRepository.buscarLentesAnamorphic().size();
        
        // Obtener el equipo más usado recientemente
        List<EquipoUtilizado> equiposRecientes = equipoRepository.buscarEquiposRecientementeUtilizados(1);
        if (!equiposRecientes.isEmpty()) {
            stats.equipoMasReciente = equiposRecientes.get(0).modelo;
        }
        
        return stats;
    }
    
    // Método para obtener modelos con su frecuencia de uso
    public Map<String, Long> obtenerModelosConFrecuencia() {
        List<Object[]> resultados = equipoRepository.buscarModelosUnicosConConteo();
        return resultados.stream()
            .collect(Collectors.toMap(
                result -> (String) result[0],
                result -> (Long) result[1]
            ));
    }
    
    public static class EstadisticasEquipo {
        public Long totalEquipos;
        public Long totalLentes;
        public Integer modelosUnicos;
        public Integer lentesAnamorphic;
        public String equipoMasReciente;
    }
}