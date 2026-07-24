package ec.edu.espe.controller;

import ec.edu.espe.model.Appointment;
import ec.edu.espe.service.AppointmentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService) {
        this.appointmentService = appointmentService;
    }

    /**
     * El endpoint para obtener todas las citas válidas
     * y retorna un Flux no bloqueante.
     */
    @GetMapping
    public Flux<Appointment> getAllAppointments() {
        return appointmentService.getValidAppointments();
    }

    /**
     * El endpoint para obtener una cita por su identificador
     * y retorna un Mono no bloqueante.
     */
    @GetMapping("/{id}")
    public Mono<Appointment> getAppointmentById(@PathVariable String id) {
        return appointmentService.findById(id);
    }
}

