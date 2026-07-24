package ec.edu.espe.service;

import ec.edu.espe.model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class AppointmentService {

    /**
     * Retorna el flujo de citas filtradas y transformadas.
     * Genera 5 citas en memoria siendo 3 válidas y 2 inválidas.
     */
    public Flux<Appointment> getValidAppointments() {
        return Flux.just(
                        new Appointment("A1", "Harvey Fonseca", "cardiología", 50.0, List.of("harveyf@gmail.com")),
                        new Appointment("A2", "Stalin Ceron", "pediatría", 0.0, List.of("stalinc@gmail.com")),      // Inválida el costo 0.0
                        new Appointment("A3", "Amelia Escobar", "dermatología", 40.0, List.of("ameliae@gmail.com")),
                        new Appointment("A4", "Adriana Palacios", "neurología", 60.0, List.of()),                  // Inválida la lista de correos vacía
                        new Appointment("A5", "Gonzalo Torres", "odontología", 35.0, List.of("gonzalot@gmail.com"))
                )
                /*
                 * OPERADOR .filter():
                 * Se agrega para aplicar la regla de negocio de forma reactiva y no bloqueante,
                 * descartando las citas cuyo costo no sea mayor a 0 o que no tengan correos de notificación.
                 */
                .filter(app -> app.getCostUsd() > 0 && !app.getNotifyEmails().isEmpty())

                /*
                 * OPERADOR .map():
                 * Se utiliza para transformar cada elemento inmutable emitido en el flujo,
                 * convirtiendo la especialidad médica a mayúsculas sin alterar su estado original.
                 */
                .map(app -> new Appointment(
                        app.getId(),
                        app.getPatientName(),
                        app.getSpecialty().toUpperCase(),
                        app.getCostUsd(),
                        app.getNotifyEmails()
                ))

                /*
                 * OPERADOR .defaultIfEmpty():
                 * Se utiliza como mecanismo de resguardo reactivo por si
                 * el filtro descarte todos los elementos y el flujo quede vacío,
                 * se emitirá automáticamente una cita genérica predeterminada.
                 */
                .defaultIfEmpty(new Appointment("DEF", "Sin Cita", "GENERAL", 0.1, List.of("soporte@meditrack.ec")));
    }

    /**
     * Busca una cita específica por su identificador.
     */
    public Mono<Appointment> findById(String id) {
        return getValidAppointments()
                /*
                 * OPERADOR .filter():
                 * Busca dentro del flujo la cita que coincida con el id solicitado de manera no bloqueante.
                 */
                .filter(app -> app.getId().equalsIgnoreCase(id))

                /*
                 * OPERADOR .next():
                 * Extrae el primer elemento coincidente del Flux convirtiendolo a un Mono.
                 */
                .next()

                /*
                 * OPERADOR .switchIfEmpty():
                 * Maneja la ausencia del elemento emitiendo un error reactivo Mono.error(),
                 * cumpliendo con el requisito de evitar llamadas bloqueantes como block() o con null.
                 */
                .switchIfEmpty(Mono.error(new IllegalArgumentException("No se ha encontrado la cita con ID: " + id)));
    }
}