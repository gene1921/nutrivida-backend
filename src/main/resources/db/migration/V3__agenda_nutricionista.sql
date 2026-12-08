-- Agenda del nutricionista: cada profesional puede tener una cuenta de usuario (rol NUTRICIONISTA)
-- para ver y gestionar solo sus citas.
-- UNIQUE: una cuenta corresponde a un solo profesional. Si la cuenta se borrara, el profesional queda sin vincular.
ALTER TABLE nutricionista
    ADD COLUMN usuario_id INT UNIQUE REFERENCES usuario (id) ON DELETE SET NULL;

-- Para buscar rápido la agenda de cada profesional
CREATE INDEX cita_nutricionista_fecha ON cita (nutricionista_id, fecha);
