package com.fotovideo.resource;

import com.fotovideo.entity.EquipoUtilizado;
import com.fotovideo.service.EquipoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Map;

@Path("/equipos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EquipoResource {
    
    @Inject
    EquipoService equipoService;
    
    @GET
    public List<EquipoUtilizado> obtenerTodosEquipos() {
        return equipoService.obtenerTodosEquipos();
    }
    
    @GET
    @Path("/{id}")
    public Response obtenerEquipo(@PathParam("id") Long id) {
        return equipoService.obtenerEquipoPorId(id)
            .map(equipo -> Response.ok(equipo).build())
            .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @GET
    @Path("/proyecto/{idProyecto}")
    public Response obtenerEquiposPorProyecto(@PathParam("idProyecto") Long idProyecto) {
        return Response.ok(equipoService.obtenerEquiposPorProyecto(idProyecto)).build();
    }
    
    @GET
    @Path("/lentes")
    public Response obtenerLentes() {
        return Response.ok(equipoService.obtenerLentesUtilizados()).build();
    }
    
    @GET
    @Path("/lentes/anamorphic")
    public Response obtenerLentesAnamorphic() {
        return Response.ok(equipoService.obtenerLentesAnamorphic()).build();
    }
    
    @GET
    @Path("/modelos")
    public Response obtenerModelosUnicos() {
        return Response.ok(equipoService.obtenerModelosUnicos()).build();
    }
    
    @GET
    @Path("/sony")
    public Response obtenerEquiposSony() {
        return Response.ok(equipoService.obtenerEquiposSony()).build();
    }
    
    @GET
    @Path("/estadisticas")
    public Response obtenerEstadisticas() {
        return Response.ok(equipoService.obtenerEstadisticasEquipos()).build();
    }
    
    @GET
    @Path("/frecuencia-modelos")
    public Response obtenerFrecuenciaModelos() {
        Map<String, Long> frecuencia = equipoService.obtenerModelosConFrecuencia();
        return Response.ok(frecuencia).build();
    }
    
    @POST
    public Response registrarEquipo(EquipoUtilizado equipo) {
        EquipoUtilizado nuevoEquipo = equipoService.registrarUsoEquipo(equipo);
        return Response.status(Response.Status.CREATED).entity(nuevoEquipo).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response actualizarEquipo(@PathParam("id") Long id, EquipoUtilizado equipo) {
        return equipoService.actualizarEquipo(id, equipo)
            .map(equipoActualizado -> Response.ok(equipoActualizado).build())
            .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @DELETE
    @Path("/{id}")
    public Response eliminarEquipo(@PathParam("id") Long id) {
        boolean eliminado = equipoService.eliminarEquipo(id);
        if (eliminado) {
            return Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).build();
    }
}