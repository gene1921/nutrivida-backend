package com.nutrivida.nutrivida_backend.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nutrivida.nutrivida_backend.dto.CitaResponse;
import com.nutrivida.nutrivida_backend.model.Cita;
import com.nutrivida.nutrivida_backend.model.Rol;
import com.nutrivida.nutrivida_backend.model.Usuario;
import com.nutrivida.nutrivida_backend.repository.CitaRepository;

// Recordatorio automático antes de la cita.
// - Una tarea programada revisa cada cierto tiempo (app.recordatorios.intervalo-ms) las citas por atender que
//   empiezan dentro de las próximas horas (app.recordatorios.horas-antes) y les marca el recordatorio en la base.
// - El frontend consulta GET /api/v1/citas/recordatorios y muestra el aviso al paciente y a su nutricionista.
// No se envían correos: el aviso aparece en la aplicación al iniciar sesión.
@Service
public class RecordatorioService {

    private static final Logger log = LoggerFactory.getLogger(RecordatorioService.class);

    private final CitaRepository citas;
    private final int horasAntes;

    public RecordatorioService(CitaRepository citas, @Value("${app.recordatorios.horas-antes:24}") int horasAntes) {
        this.citas = citas;
        this.horasAntes = horasAntes;
    }

    // Genera los recordatorios de las citas que empiezan dentro de las próximas "horasAntes" horas
    @Scheduled(initialDelayString = "${app.recordatorios.espera-inicial-ms:10000}",
            fixedDelayString = "${app.recordatorios.intervalo-ms:300000}")
    @Transactional
    public void generarRecordatorios() {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime limite = ahora.plusHours(horasAntes);
        List<Cita> proximas = citas.sinRecordatorio(ahora.toLocalDate(), limite.toLocalDate()).stream()
                .filter(c -> c.inicio().isAfter(ahora) && !c.inicio().isAfter(limite))
                .toList();
        proximas.forEach(c -> c.setRecordatorioEn(ahora));
        if (!proximas.isEmpty()) {
            log.info("Recordatorios generados para {} cita(s): {}", proximas.size(),
                    proximas.stream().map(Cita::getId).toList());
        }
    }

    // Recordatorios vigentes del usuario: el paciente ve los de sus citas, el nutricionista los de su agenda
    // y el ADMIN todos. Solo citas que todavía no empiezan.
    @Transactional(readOnly = true)
    public List<CitaResponse> deUsuario(Usuario actual) {
        LocalDateTime ahora = LocalDateTime.now();
        String rol = actual.getRol().getNombre();
        return citas.conRecordatorio(ahora.toLocalDate()).stream()
                .filter(c -> c.inicio().isAfter(ahora))
                .filter(c -> switch (rol) {
                    case Rol.ADMIN -> true;
                    case Rol.NUTRICIONISTA -> c.getNutricionista().getCuenta() != null
                            && c.getNutricionista().getCuenta().getId().equals(actual.getId());
                    default -> c.getPaciente().getId().equals(actual.getId());
                })
                .map(CitaResponse::de)
                .toList();
    }
}
