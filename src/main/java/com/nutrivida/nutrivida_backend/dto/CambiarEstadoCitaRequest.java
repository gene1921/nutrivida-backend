package com.nutrivida.nutrivida_backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

// Cambio de estado de una solicitud por el ADMIN o por el nutricionista de la cita
public record CambiarEstadoCitaRequest(
        @Schema(example = "Confirmada",
                allowableValues = { "Pendiente", "Confirmada", "Reprogramada", "Cancelada", "Rechazada", "Atendida", "No asistió" })
        @NotBlank(message = "El estado es obligatorio.")
        @Pattern(regexp = "Pendiente|Confirmada|Reprogramada|Cancelada|Rechazada|Atendida|No asistió",
                message = "El estado debe ser Pendiente, Confirmada, Reprogramada, Cancelada, Rechazada, Atendida o No asistió.")
        String estado) {
}
