package com.fotovideo.resource;

import com.fotovideo.entity.VentaReedicion;
import com.fotovideo.service.VentaService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.Optional;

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
        // CORRECCIÓN: Usar Optional correctamente
        Optional<VentaReedicion> ventaOpt = ventaService.obtenerVentaPorId(id);
        
        if (ventaOpt.isPresent()) {
            return Response.ok(ventaOpt.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Venta no encontrada con id: \" + id}")
                         .build();
        }
        
        // Alternativa más elegante con map (Java 8+ style):
        // return ventaService.obtenerVentaPorId(id)
        //     .map(venta -> Response.ok(venta).build())
        //     .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @GET
    @Path("/tipo/{tipo}")
    public Response obtenerVentasPorTipo(@PathParam("tipo") String tipoVenta) {
        return Response.ok(ventaService.obtenerVentasPorTipo(tipoVenta)).build();
    }
    
    @GET
    @Path("/recientes/{limite}")
    public Response obtenerVentasRecientes(@PathParam("limite") int limite) {
        return Response.ok(ventaService.obtenerVentasRecientes(limite)).build();
    }
    
    @GET
    @Path("/rango-fechas")
    public Response obtenerVentasPorRangoFechas(
            @QueryParam("inicio") String inicioStr,
            @QueryParam("fin") String finStr) {
        
        try {
            // Aquí necesitarías convertir los String a LocalDateTime
            // Esto es un ejemplo, necesitarías implementar la conversión
            // LocalDateTime inicio = LocalDateTime.parse(inicioStr);
            // LocalDateTime fin = LocalDateTime.parse(finStr);
            // List<VentaReedicion> ventas = ventaService.obtenerVentasPorRangoFechas(inicio, fin);
            
            return Response.ok("{\"mensaje\": \"Implementar conversión de fechas\"}").build();
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                         .entity("{\"error\": \"Formato de fecha inválido\"}")
                         .build();
        }
    }
    
    @POST
    public Response crearVenta(VentaReedicion venta) {
        VentaReedicion nuevaVenta = ventaService.crearVenta(venta);
        return Response.status(Response.Status.CREATED).entity(nuevaVenta).build();
    }
    
    @PUT
    @Path("/{id}")
    public Response actualizarVenta(@PathParam("id") Long id, VentaReedicion venta) {
        // CORRECCIÓN: Manejar el Optional correctamente
        Optional<VentaReedicion> ventaActualizadaOpt = ventaService.actualizarVenta(id, venta);
        
        if (ventaActualizadaOpt.isPresent()) {
            return Response.ok(ventaActualizadaOpt.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Venta no encontrada con id: \" + id}")
                         .build();
        }
        
        // Alternativa con map:
        // return ventaService.actualizarVenta(id, venta)
        //     .map(ventaActualizada -> Response.ok(ventaActualizada).build())
        //     .orElse(Response.status(Response.Status.NOT_FOUND).build());
    }
    
    @POST
    @Path("/reimpresion/archivo/{idArchivo}")
    public Response crearReimpresion(@PathParam("idArchivo") Long idArchivo, VentaReedicion venta) {
        // CORRECCIÓN: Manejar el Optional del servicio
        Optional<VentaReedicion> reimpresionOpt = ventaService.crearReimpresion(idArchivo, venta);
        
        if (reimpresionOpt.isPresent()) {
            return Response.status(Response.Status.CREATED).entity(reimpresionOpt.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Archivo no encontrado con id: \" + idArchivo}")
                         .build();
        }
    }
    
    @POST
    @Path("/reedicion/proyecto/{idProyecto}")
    public Response crearReedicion(@PathParam("idProyecto") Long idProyecto, VentaReedicion venta) {
        // CORRECCIÓN: Manejar el Optional del servicio
        Optional<VentaReedicion> reedicionOpt = ventaService.crearReedicion(idProyecto, venta);
        
        if (reedicionOpt.isPresent()) {
            return Response.status(Response.Status.CREATED).entity(reedicionOpt.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Proyecto no encontrado con id: \" + idProyecto}")
                         .build();
        }
    }
    
    @PUT
    @Path("/{id}/completar")
    public Response completarVenta(@PathParam("id") Long id) {
        // CORRECCIÓN: Manejar el Optional del servicio
        Optional<VentaReedicion> ventaCompletadaOpt = ventaService.completarVenta(id);
        
        if (ventaCompletadaOpt.isPresent()) {
            return Response.ok(ventaCompletadaOpt.get()).build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Venta no encontrada con id: \" + id}")
                         .build();
        }
    }
    
    @GET
    @Path("/estadisticas/ingresos")
    public Response obtenerIngresosTotales() {
        Double ingresos = ventaService.calcularIngresosTotales();
        return Response.ok().entity("{\"ingresos_totales\": " + ingresos + "}").build();
    }
    
    @GET
    @Path("/estadisticas/completas")
    public Response obtenerEstadisticasCompletas() {
        VentaService.EstadisticasVenta estadisticas = ventaService.obtenerEstadisticasVentas();
        return Response.ok(estadisticas).build();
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
    
    @DELETE
    @Path("/{id}")
    public Response eliminarVenta(@PathParam("id") Long id) {
        // Si implementas eliminación en el servicio
        boolean eliminado = false; // ventaService.eliminarVenta(id);
        if (eliminado) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND)
                         .entity("{\"mensaje\": \"Venta no encontrada con id: \" + id}")
                         .build();
        }
    }
}