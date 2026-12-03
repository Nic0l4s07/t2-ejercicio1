package pe.hotel.service;

import pe.hotel.model.Reserva;
import pe.hotel.repository.RepositorioReserva;

import java.time.LocalDate;

public class ServicioRegistroHabitacion {

    public static final String DATOS_REQUERIDOS = "Debe ingresar los datos requeridos";
    public static final String HABITACION_INVALIDA = "Ingrese una habitación valida";
    public static final String NOMBRE_INVALIDO = "Recuerde que el nombre del cliente debe contener al menos cuatro caracteres";
    public static final String FECHA_INVALIDA = "Debe ingresar una fecha valida";
    public static final String REGISTRO_EXITOSO = "El registro ha sido exitoso";

    private final RepositorioReserva repositorioReserva;
    private final ProveedorFecha proveedorFecha;

    public ServicioRegistroHabitacion(RepositorioReserva repositorioReserva, ProveedorFecha proveedorFecha) {
        this.repositorioReserva = repositorioReserva;
        this.proveedorFecha = proveedorFecha;
    }

    public String registrar(String numeroHabitacion, String nombreCliente, LocalDate fechaReserva) {
        if (!numeroHabitacion.matches("[123]\\d{2}")) {
            return HABITACION_INVALIDA;
        }
        if (!nombreCliente.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ]{4,}")) {
            return NOMBRE_INVALIDO;
        }
        if (!fechaReserva.isAfter(proveedorFecha.fechaActual())) {
            return FECHA_INVALIDA;
        }
        repositorioReserva.guardar(new Reserva(numeroHabitacion, nombreCliente, fechaReserva));
        return REGISTRO_EXITOSO;
    }
}
