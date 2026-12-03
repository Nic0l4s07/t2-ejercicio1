package pe.hotel.model;

import java.time.LocalDate;

public class Reserva {

    private final String numeroHabitacion;
    private final String nombreCliente;
    private final LocalDate fechaReserva;

    public Reserva(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        this.numeroHabitacion = numeroHabitacion;
        this.nombreCliente = nombreCliente;
        this.fechaReserva = fechaReserva;
    }

    public String getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public LocalDate getFechaReserva() {
        return fechaReserva;
    }
}
