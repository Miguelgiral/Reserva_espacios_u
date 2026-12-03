package co.edu.autonoma.reservasespaciosapi.dto;

import java.time.LocalDateTime;
import co.edu.autonoma.reservasespaciosapi.entity.ReservaEntity;

import co.edu.autonoma.reservasespaciosapi.domain.EstadoReserva;

public record ReservaResponse(
        Long id,
        Long usuarioId,
        String nombreUsuario,
        Long espacioId,
        String nombreEspacio,
        LocalDateTime fechaInicio,
        LocalDateTime fechaFin,
        Integer cantidadAsistentes,
        EstadoReserva estado
) {
    public static ReservaResponse desde(ReservaEntity entity) {
        return new ReservaResponse(
                entity.getId(), entity.getUsuario().getId(), entity.getUsuario().getNombre(),
                entity.getEspacio().getId(), entity.getEspacio().getNombre(),
                entity.getFechaInicio(), entity.getFechaFin(),
                entity.getCantidadAsistentes(), entity.getEstado());
    }
}