package pe.hotel.service;

import pe.hotel.model.Reserva;
import pe.hotel.repository.RepositorioReserva;

import java.time.LocalDate;

public class ServicioRegistroHabitacion {

    private final RepositorioReserva repositorioReserva;
    private final ProveedorFecha proveedorFecha;

    public ServicioRegistroHabitacion(RepositorioReserva repositorioReserva, ProveedorFecha proveedorFecha) {
        this.repositorioReserva = repositorioReserva;
        this.proveedorFecha = proveedorFecha;
    }

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (!numeroHabitacion.matches("[123]\\d{2}")) {
            return "Ingrese una habitación valida";
        }
        repositorioReserva.guardar(new Reserva(numeroHabitacion, nombreCliente, fechaReserva));
        return "El registro ha sido exitoso";
    }
}
