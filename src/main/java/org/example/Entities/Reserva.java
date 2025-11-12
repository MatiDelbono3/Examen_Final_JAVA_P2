package org.example.Entities;

import jakarta.persistence.*;
import org.example.DTO.Sala;

import java.util.Date;
@Entity
@Table(name="Reserva")
public class Reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Column(name = "SalaId")
    private int SalaId;
    @Column(name = "fechaHoraReserva")
    private Date fechaHoraReserva;
    @Column(name = "duracionHoras")
    private String duracionHoras;
    @Column(name = "estado")
    private int estado;
    @Column(name = "motivo")
    private int motivo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "post_id")
    private Sala sala;

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public int getSalaId() {
        return SalaId;
    }

    public void setSalaId(int salaId) {
        SalaId = salaId;
    }

    public Date getFechaHoraReserva() {
        return fechaHoraReserva;
    }

    public void setFechaHoraReserva(Date fechaHoraReserva) {
        this.fechaHoraReserva = fechaHoraReserva;
    }

    public String getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(String duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }

    public int getMotivo() {
        return motivo;
    }

    public void setMotivo(int motivo) {
        this.motivo = motivo;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
}