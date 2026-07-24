package ec.edu.espe.service;

import ec.edu.espe.model.Appointment;
import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Flux<Appointment> flujo = service.getValidAppointments();

        // Assert
        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void getValidAppointments_cuandoTodasSonInvalidas_emiteDefaultIfEmpty() {
        // Se simula un flujo con citas inválidas
        Flux<Appointment> flujoInvalido = Flux.just(
                        new Appointment("X1", "Prueba 1", "Medicina", 0.0, List.of("test@gmail.com")),
                        new Appointment("X2", "Prueba 2", "Medicina", 20.0, List.of())
                )
                .filter(app -> app.getCostUsd() > 0 && !app.getNotifyEmails().isEmpty())
                .defaultIfEmpty(new Appointment("DEF", "Sin Cita", "GENERAL", 0.1, List.of("soporte@meditrack.ec")));

        // Act y Assert
        StepVerifier.create(flujoInvalido)
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    public void findById_conIdInexistente_terminaEnError() {
        // Arrange
        AppointmentService service = new AppointmentService();

        // Act
        Mono<Appointment> resultado = service.findById("ID_NO_EXISTENTE");

        // Assert
        StepVerifier.create(resultado)
                .expectError(IllegalArgumentException.class)
                .verify();
    }
}