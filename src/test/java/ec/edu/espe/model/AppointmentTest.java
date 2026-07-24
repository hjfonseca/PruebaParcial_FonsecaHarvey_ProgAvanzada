package ec.edu.espe.model;

import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class AppointmentTest {

    @Test
    public void getters_datosValidos_retornanValoresCorrectos() {
        // Arrange
        List<String> emails = List.of("harveyf@gmail.com");

        // Act
        Appointment appointment = new Appointment("A1", "Harvey Fonseca", "CARDIOLOGÍA", 50.0, emails);

        // Assert
        assertEquals("A1", appointment.getId());
        assertEquals("Harvey Fonseca", appointment.getPatientName());
        assertEquals("CARDIOLOGÍA", appointment.getSpecialty());
        assertEquals(Double.valueOf(50.0), appointment.getCostUsd());
        assertEquals(emails, appointment.getNotifyEmails());
    }

    @Test
    public void constructor_copiaDefensiva_mantieneInmutabilidad() {
        // Arrange
        List<String> originalEmails = new ArrayList<>();
        originalEmails.add("harveyf@gmail.com");
        Appointment appointment = new Appointment("A1", "Harvey Fonseca", "CARDIOLOGÍA", 50.0, originalEmails);

        // Se mofidica la lista externa original
        originalEmails.add("modificacion_externa@gmail.com");

        // La lista interna no debe sufrir modificaciones ni compartir la misma referencia de memoria
        assertEquals(1, appointment.getNotifyEmails().size());
        assertNotSame(originalEmails, appointment.getNotifyEmails());
    }
}