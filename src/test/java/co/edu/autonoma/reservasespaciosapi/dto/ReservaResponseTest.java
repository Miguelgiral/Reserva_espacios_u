package co.edu.autonoma.reservasespaciosapi.dto;

import static org.assertj.core.api.Assertions.assertThat;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;
import co.edu.autonoma.reservasespaciosapi.domain.EstadoReserva;
import co.edu.autonoma.reservasespaciosapi.entity.*;

class ReservaResponseTest {
    @Test
    void desde_conReservaExistente_convierteTodosLosDatosAlDto() {
        // Arrange
        UsuarioEntity usuario = new UsuarioEntity();
        usuario.setId(1L);
        usuario.setNombre("Juan");
        EspacioEntity espacio = new EspacioEntity();
        espacio.setId(10L);
        espacio.setNombre("Aula 1");
        LocalDateTime inicio = LocalDateTime.of(2027, 1, 15, 10, 0);
        LocalDateTime fin = inicio.plusHours(2);
        ReservaEntity reserva = new ReservaEntity(inicio, fin, 4,
                EstadoReserva.CONFIRMADA, usuario, espacio);
        reserva.setId(100L);

        // Act
        ReservaResponse respuesta = ReservaResponse.desde(reserva);

        // Assert
        assertThat(respuesta.id()).isEqualTo(100L);
        assertThat(respuesta.usuarioId()).isEqualTo(1L);
        assertThat(respuesta.nombreUsuario()).isEqualTo("Juan");
        assertThat(respuesta.espacioId()).isEqualTo(10L);
        assertThat(respuesta.nombreEspacio()).isEqualTo("Aula 1");
        assertThat(respuesta.fechaInicio()).isEqualTo(inicio);
        assertThat(respuesta.fechaFin()).isEqualTo(fin);
        assertThat(respuesta.cantidadAsistentes()).isEqualTo(4);
        assertThat(respuesta.estado()).isEqualTo(EstadoReserva.CONFIRMADA);
    }
}
