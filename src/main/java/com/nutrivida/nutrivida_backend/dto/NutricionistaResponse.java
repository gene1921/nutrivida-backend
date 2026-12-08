package com.nutrivida.nutrivida_backend.dto;

import com.nutrivida.nutrivida_backend.model.Nutricionista;

// usuarioId: cuenta vinculada al profesional (null si aún no tiene)
public record NutricionistaResponse(
        Integer id, String codigo, String nombre, String especialidad, String dias, String horario, Integer usuarioId) {

    public static NutricionistaResponse de(Nutricionista n) {
        return new NutricionistaResponse(n.getId(), n.getCodigo(), n.getNombre(), n.getEspecialidad(),
                n.getDias(), n.getHorario(), n.getCuenta() == null ? null : n.getCuenta().getId());
    }
}
