package com.fotovideo.resource;

import com.fotovideo.entity.VentaReedicion;
import com.fotovideo.service.VentaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/ventas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class VentaResource {
    
    @Inject
    VentaService ventaService;
    
    @GET
    public List<VentaReedicion> obtenerTodasVentas() {
        return ventaService.obtenerTodasVentas();
    }
    
    @GET
    @Path("/{id}")
    public Response obtenerVenta(@PathParam("id") Long id) {
        VentaReedicion venta = ventaService.obtenerVentaPorId(id);
        if (venta == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(venta).build();
    }
    
    @POST
    public Response crearVenta(VentaReedicion venta) {
        VentaReedicion nuevaVenta = ventaService.crearVenta(venta);
        return Response.status(Response.Status.CREATED).entity(nuevaVenta).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response actualizarVenta(@PathParam("id") Long id, VentaReedicion venta) {
        VentaReedicion ventaActualizada = ventaService.actualizarVenta(id, venta);
        if (ventaActualizada == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(ventaActualizada).build();
    }
    
    @GET
    @Path("/tipo/{tipo}")
    public Response obtenerVentasPorTipo(@PathParam("tipo") String tipoVenta) {
        return Response.ok(ventaService.obtenerVentasPorTipo(tipoVenta)).build();
    }
    
    @POST
    @Path("/reimpresion/archivo/{idArchivo}")
    public Response crearReimpresion(@PathParam("idArchivo") Long idArchivo, VentaReedicion venta) {
        VentaReedicion nuevaReimpresion = ventaService.crearReimpresion(idArchivo, venta);
        if (nuevaReimpresion == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.status(Response.Status.CREATED).entity(nuevaReimpresion).build();
    }
    
    @POST
    @Path("/reedicion/proyecto/{idProyecto}")
    public Response crearReedicion(@PathParam("idProyecto") Long idProyecto, VentaReedicion venta) {
        VentaReedicion nuevaReedicion = ventaService.crearReedicion(idProyecto, venta);
        if (nuevaReedicion == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.status(Response.Status.CREATED).entity(nuevaReedicion).build();
    }
    
    @GET
    @Path("/estadisticas/ingresos")
    public Response obtenerIngresosTotales() {
        Double ingresos = ventaService.calcularIngresosTotales();
        return Response.ok().entity("{\"ingresos_totales\": " + ingresos + "}").build();
    }
    
    @GET
    @Path("/reimpresiones/archivo/{idArchivo}")
    public Response obtenerReimpresionesArchivo(@PathParam("idArchivo") Long idArchivo) {
        return Response.ok(ventaService.obtenerReimpresionesPorArchivo(idArchivo)).build();
    }
    
    @GET
    @Path("/reediciones/proyecto/{idProyecto}")
    public Response obtenerReedicionesProyecto(@PathParam("idProyecto") Long idProyecto) {
        return Response.ok(ventaService.obtenerReedicionesPorProyecto(idProyecto)).build();
    }
}