package org.example.Services;
import java.util.List;

import org.example.DTO.Sala;
import org.example.Repositories.SalaDAO;

public class SalaService {

    private SalaDAO salaDAO;

    public  SalaService( SalaDAO salaDAO)
    {
        this.salaDAO = salaDAO;
    }

    public void CrearSala(Sala sala) {

        if (sala.getNumeroSala() <0 ) {
            throw new IllegalArgumentException("numero no valido");
        }
        if (sala.getEdificio() ==null || sala.getEdificio().isEmpty() ) {
            throw new IllegalArgumentException("Capacidad invalida");
        }
        if (sala.getCapacidadSala()<0) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }
        if (sala.getRecursosDisponibles() == null || sala.getRecursosDisponibles().isEmpty()) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }

        salaDAO.CrearSala(sala);
    }

    public List<Sala> ObtenerSalas() {
        return salaDAO.ObtenerSalas();
    }

    public void ActualizarSala(int  id, String Edificio, int numeroSala, int Capacidad, String recursosDisponibles) {

        if ( id <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }


        if (Edificio == null || Edificio.isEmpty()) {
            throw new IllegalArgumentException("El edificio es obligatorio");
        }
        if ( numeroSala <0) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }
        if (Capacidad <0) {
            throw new IllegalArgumentException("El teléfono debe tener al menos 10 dígitos");
        }
        if (recursosDisponibles == null || recursosDisponibles.isEmpty()) {
            throw new IllegalArgumentException("El correo electrónico no es válido");
        }


        salaDAO.ActualizarSala(id, Edificio, numeroSala, Capacidad, recursosDisponibles);
    }

    public void EliminarSala(Integer id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID de paciente no válido");
        }

        salaDAO.EliminarSala(id);
    }
}
