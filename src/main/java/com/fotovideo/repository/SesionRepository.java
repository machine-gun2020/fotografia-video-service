package com.fotovideo.repository;

import com.fotovideo.entity.SesionTrabajo;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class SesionRepository implements PanacheRepository<SesionTrabajo> {
    
    public List<SesionTrabajo> buscarPorProyecto(Long idProyecto) {
        return find("proyecto.idProyecto order by fechaSesion desc", idProyecto).list();
    }
    
    public List<SesionTrabajo> buscarPorRangoFechas(LocalDateTime inicio, LocalDateTime fin) {
        return find("fechaSesion between ?1 and ?2 order by fechaSesion", inicio, fin).list();
    }
    
    public List<SesionTrabajo> buscarPorUbicacion(String ubicacion) {
        return find("LOWER(ubicacion) LIKE LOWER(?1)", "%" + ubicacion + "%").list();
    }
    
    public List<SesionTrabajo> buscarPorLenteUtilizado(String lente) {
        return find("lentePrincipal", lente).list();
    }
    
    public List<SesionTrabajo> buscarSesionesConLenteAnamorphic() {
        return find("lentePrincipal like '%anamorphic%' or lentePrincipal like '%anamórfico%'").list();
    }
}