package pe.hotel.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import pe.hotel.model.Reserva;
import pe.hotel.repository.RepositorioReserva;

@ExtendWith(MockitoExtension.class)
class ServicioRegistroHabitacionTest {

    @Mock
    private RepositorioReserva repositorioReserva;

    @Mock
    private ProveedorFecha proveedorFecha;

    @InjectMocks
    private ServicioRegistroHabitacion servicio;

    private static final LocalDate HOY = LocalDate.of(2026, 12, 3);

    @Test
    @DisplayName("HAB-001: Registrar exitosamente cuando los datos son validos")
    void shouldRegisterSuccessfullyWhenDataIsValid() {
        // El proveedor de fecha se usara al validar la fecha mas adelante;
        // se declara lenient para que esta prueba no dependa de ese orden.
        lenient().when(proveedorFecha.fechaActual()).thenReturn(HOY);

        String resultado = servicio.registrar("101", "Carlos", HOY.plusDays(5));

        assertEquals("El registro ha sido exitoso", resultado);
        verify(repositorioReserva).guardar(any(Reserva.class));
    }

    @Test
    @DisplayName("HAB-002: Rechazar cuando el numero de habitacion es invalido")
    void shouldRejectWhenRoomNumberIsInvalid() {
        String resultado = servicio.registrar("401", "Carlos", HOY.plusDays(5));

        assertEquals("Ingrese una habitación valida", resultado);
        verify(repositorioReserva, never()).guardar(any());
    }

    @Test
    @DisplayName("HAB-003: Rechazar cuando el nombre tiene menos de cuatro caracteres")
    void shouldRejectWhenClientNameIsTooShort() {
        String resultado = servicio.registrar("101", "Ana", HOY.plusDays(5));

        assertEquals("Recuerde que el nombre del cliente debe contener al menos cuatro caracteres", resultado);
        verify(repositorioReserva, never()).guardar(any());
    }

    @Test
    @DisplayName("HAB-004: Rechazar cuando la fecha de reserva no es mayor a la actual")
    void shouldRejectWhenReservationDateIsNotAfterToday() {
        when(proveedorFecha.fechaActual()).thenReturn(HOY);

        String resultado = servicio.registrar("101", "Carlos", HOY);

        assertEquals("Debe ingresar una fecha valida", resultado);
        verify(repositorioReserva, never()).guardar(any());
    }
}
