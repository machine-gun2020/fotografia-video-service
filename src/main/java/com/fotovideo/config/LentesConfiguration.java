package com.fotovideo.config;

import jakarta.enterprise.context.ApplicationScoped;
import java.util.Map;

@ApplicationScoped
public class LentesConfiguration {
    
    private final Map<String, String> configuracionesLentes = Map.of(
        "SIRUI_40mm_ANAMORPHIC", "Apertura: T1.8, Tipo: Anamórfico, Uso: Cinematografía",
        "SIRUI_16mm_F1.2", "Apertura: F1.2, Tipo: Gran Angular, Uso: Paisajes/Arquitectura",
        "SIRUI_75mm_F1.2", "Apertura: F1.2, Tipo: Telephoto, Uso: Retratos/Producto",
        "SONY_18-110mm_F4", "Apertura: F4, Tipo: Zoom, Uso: Video/Versatilidad"
    );
    
    public String obtenerConfiguracionLente(String lente) {
        return configuracionesLentes.getOrDefault(lente, "Configuración no especificada");
    }
}