package org.example;

import java.time.LocalDate;

import org.example.DTO.Sala;

import org.example.Repositories.SalaDAO;
import org.example.Services.SalaService;


public class Main {

    public static void main(String[] args) {


        SalaService salaService = new SalaService(new SalaDAO());


        try {
            Sala nuevaSala = new Sala( 1, "Piemonte", 3, 25, "televisor LED");
            salaService.CrearSala(nuevaSala);
            System.out.println("Sala creada con éxito");

        } catch (IllegalArgumentException e) {
            System.out.println("Error al crear sala: " + e.getMessage());
        }


        try {
            System.out.println("Listado de salas:");
            salaService.ObtenerSalas().forEach(sala -> {
                System.out.println(sala.getNumeroSala() + " " );
            });
        } catch (Exception e) {
            System.out.println("Error al obtener salas: " + e.getMessage());
        }


        try {
            salaService.ActualizarSala(1, "Piemonte", 4, 15, "Pizarra interactiva");
            System.out.println("Paciente actualizado con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al actualizar paciente: " + e.getMessage());
        }


        try {
            salaService.EliminarSala(1);
            System.out.println("Sala eliminada con éxito");
        } catch (IllegalArgumentException e) {
            System.out.println("Error al eliminar sala: " + e.getMessage());
        }



    }
}
