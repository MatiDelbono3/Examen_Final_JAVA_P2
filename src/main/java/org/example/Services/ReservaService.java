package org.example.Services;
import java.time.LocalDate;
import java.util.List;

import org.example.DTO.Reserva;
import org.example.Repositories.ReservaDAO;
public class ReservaService {

        private ReservaDAO ReservaDAO;



        public List<Reserva> ObtenerReservas(LocalDate fechaInicio, LocalDate fechaFin, String estado, String motivo) {

            if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
                throw new IllegalArgumentException("La fecha de inicio no puede ser posterior a la fecha de fin");
            }

            if (estado != null && !estado.matches("Pendiente|Completada|Cancelada")) {
                throw new IllegalArgumentException("El estado de la cita debe ser 'Pendiente', 'Completada' o 'Cancelada'");
            }

            if (motivo != null && motivo.length() < 3) {
                throw new IllegalArgumentException("El motivo de consulta debe tener al menos 3 caracteres");
            }

            return ReservaDAO.ObtenerReservas(fechaInicio, fechaFin, estado, motivo);
        }
    }

