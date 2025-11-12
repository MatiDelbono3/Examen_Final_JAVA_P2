package org.example.Entities;

import jakarta.persistence.*;
import org.example.DTO.Reserva;

import java.util.Date;
import java.util.List;

@Entity
@Table(name="SalaEstudio")
public class Sala {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Column(name = "Edificio")
    private String Edificio;
    @Column(name = "numeroSala")
    private int numeroSala;
    @Column(name = "Capacidad")
    private String capacidad;
    @Column(name = "recursosDisponibles")
    private Date recursosDisponibles;
    @OneToMany(mappedBy = "Sala", fetch = FetchType.LAZY)
    private List<Reserva> reservas;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getEdificio() {
        return Edificio;
    }

    public void setEdificio(String edificio) {
        Edificio = edificio;
    }

    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }



    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    public String getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(String capacidad) {
        this.capacidad = capacidad;
    }

    public Date getRecursosDisponibles() {
        return recursosDisponibles;
    }

    public void setRecursosDisponibles(Date recursosDisponibles) {
        this.recursosDisponibles = recursosDisponibles;
    }
}