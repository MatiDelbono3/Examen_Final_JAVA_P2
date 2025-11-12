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
import org.example.DTO.Sala;
import org.hibernate.Session;
public class SalaDAO {
    public void CrearSala(Sala sala) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            session.save(sala);
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<org.example.DTO.Sala> ObtenerSalas() {
        try (Session session = HibernateUtils.getSession()) {
            CriteriaBuilder builder =  session.getCriteriaBuilder();
            CriteriaQuery<org.example.DTO.Sala> criteria = builder.createQuery(org.example.DTO.Sala.class);
            Root<Sala> root = criteria.from(Sala.class);
            criteria.select(root);
            return session.createQuery(criteria).getResultList();
        }
    }

    public void ActualizarSala(int id, String Edificio, int numeroSala, int capacidad, String recursosDisponibles) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Sala sala = session.get(Sala.class, id);
            if (sala != null) {
                sala.setEdificio(Edificio);
                sala.setNumeroSala(numeroSala);
                sala.setCapacidadSala(capacidad);
                sala.setRecursosDisponibles(recursosDisponibles);
                session.update(sala);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void EliminarSala(int id) {
        try (Session session = HibernateUtils.getSession()) {
            session.beginTransaction();
            Sala sala= session.get(Sala.class, id);
            if (sala != null) {
                session.delete(sala);
                session.getTransaction().commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

