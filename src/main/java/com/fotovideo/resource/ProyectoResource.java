package com.fotovideo.resource;

import com.fotovideo.entity.ProyectoFotografia;
import com.fotovideo.service.ProyectoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.Optional;

@Path("/proyectos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProyectoResource {
    
    @Inject
    ProyectoService proyectoService;
    
    @GET
    @Path("/{id}")
    public Response obtenerProyecto(@PathParam("id") Long id) {
        // CORRECCIÓN: Usar Optional correctamente
        Optional<ProyectoFotografia> proyectoOpt = proyectoService.obtenerProyectoPorId(id);
        
        return proyectoOpt.map(proyecto -> Response.ok(proyecto).build())
                        .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @PUT
    @Path("/{id}")
    public Response actualizarProyecto(@PathParam("id") Long id, ProyectoFotografia proyecto) {
        // CORRECCIÓN: Usar Optional correctamente
        Optional<ProyectoFotografia> proyectoActualizadoOpt = proyectoService.actualizarProyecto(id, proyecto);
        
        return proyectoActualizadoOpt.map(proyectoActualizado -> Response.ok(proyectoActualizado).build())
                                   .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @PUT
    @Path("/{id}/completar")
    public Response completarProyecto(@PathParam("id") Long id) {
        // CORRECCIÓN: Usar Optional correctamente
        Optional<ProyectoFotografia> proyectoCompletadoOpt = proyectoService.completarProyecto(id);
        
        return proyectoCompletadoOpt.map(proyectoCompletado -> Response.ok(proyectoCompletado).build())
                                  .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    // Los demás métodos que no retornan Optional permanecen igual
    @GET
    public Response obtenerTodosProyectos() {
        return Response.ok(proyectoService.obtenerTodosProyectos()).build();
    }
    
    @POST
    public Response crearProyecto(ProyectoFotografia proyecto) {
        try {
            ProyectoFotografia nuevoProyecto = proyectoService.crearProyecto(proyecto);
            return Response.status(Response.Status.CREATED).entity(nuevoProyecto).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                         .entity("{\"error\": \"" + e.getMessage() + "\"}")
                         .build();
        }
    }
    
    @GET
    @Path("/estadisticas")
    public Response obtenerEstadisticas() {
        return Response.ok(proyectoService.obtenerEstadisticas()).build();
    }
}