-- Recordatorio automático: momento en que el backend generó el aviso previo de la cita (NULL = todavía no).
-- Lo completa una tarea programada (RecordatorioService) antes de la hora de la cita.
ALTER TABLE cita
    ADD COLUMN recordatorio_en TIMESTAMP;
