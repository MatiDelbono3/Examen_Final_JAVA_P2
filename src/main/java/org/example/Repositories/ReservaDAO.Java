package org.example.Repositories;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.time.LocalDate;

import org.example.Connections.HibernateUtils;
import org.example.DTO.Reserva;
import org.hibernate.Session;


public class ReservaDAO {
    public List<Reserva> ObtenerReservas(LocalDate fechaInicio, LocalDate fechaFin, String estado, String motivo) {
        try (Session session = HibernateUtils.getSession()) {

            CriteriaBuilder builder = session.getCriteriaBuilder();
            CriteriaQuery<Reserva> query = builder.createQuery(Reserva.class);
            Root<Reserva> root = query.from(Reserva.class);

            List<jakarta.persistence.criteria.Predicate> predicates = new ArrayList<>();

            // Fecha criteria
            if (fechaInicio != null && fechaFin != null) {
                predicates.add(builder.between(root.get("fechaCita"), fechaInicio, fechaFin));
            } else if (fechaInicio != null) {
                predicates.add(builder.equal(root.get("fechaCita"), fechaInicio));
            }

            // Estado criteria
            if (estado != null && !estado.isEmpty()) {
                predicates.add(builder.equal(root.get("estado"), estado));
            }

            // Motivo  criteria
            if (motivo != null && !motivo.isEmpty()) {
                predicates.add(builder.like(root.get("motivoConsulta"), "%" + motivo + "%"));
            }

            // Add where clause only if there are predicates
            if (!predicates.isEmpty()) {
                query.where(predicates.toArray(new jakarta.persistence.criteria.Predicate[0]));
            }

            // Usar TypedQuery en lugar de Query
            return session.createQuery(query).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }
}
