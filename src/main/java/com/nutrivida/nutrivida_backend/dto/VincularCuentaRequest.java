package com.nutrivida.nutrivida_backend.dto;

import io.swagger.v3.oas.annotations.media.Schema;

// Vincula (o desvincula, con null) la cuenta de usuario de un profesional
public record VincularCuentaRequest(
        @Schema(example = "5", nullable = true, description = "Id de un usuario activo con rol NUTRICIONISTA, o null para desvincular")
        Integer usuarioId) {
}
