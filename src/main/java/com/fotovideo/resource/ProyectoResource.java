package com.fotovideo.resource;

import com.fotovideo.entity.ProyectoFotografia;
import com.fotovideo.service.ProyectoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/proyectos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProyectoResource {
    
    @Inject
    ProyectoService proyectoService;
    
    @GET
    public List<ProyectoFotografia> obtenerTodosProyectos() {
        return proyectoService.obtenerTodosProyectos();
    }
    
    @GET
    @Path("/{id}")
    public Response obtenerProyecto(@PathParam("id") Long id) {
        ProyectoFotografia proyecto = proyectoService.obtenerProyectoPorId(id);
        if (proyecto == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(proyecto).build();
    }
    
    @POST
    public Response crearProyecto(ProyectoFotografia proyecto) {
        ProyectoFotografia nuevoProyecto = proyectoService.crearProyecto(proyecto);
        return Response.status(Response.Status.CREATED).entity(nuevoProyecto).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response actualizarProyecto(@PathParam("id") Long id, ProyectoFotografia proyecto) {
        ProyectoFotografia proyectoActualizado = proyectoService.actualizarProyecto(id, proyecto);
        if (proyectoActualizado == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(proyectoActualizado).build();
    }
    
    @GET
    @Path("/{id}/archivos")
    public Response obtenerArchivosProyecto(@PathParam("id") Long id) {
        return Response.ok(proyectoService.obtenerArchivosPorProyecto(id)).build();
    }
    
    @GET
    @Path("/{id}/ventas")
    public Response obtenerVentasProyecto(@PathParam("id") Long id) {
        return Response.ok(proyectoService.obtenerVentasPorProyecto(id)).build();
    }
}