package org.example.DTO;

public class Sala {
    private int id;
    private String edificio;
    private int numeroSala;
    private int capacidadSala;
    private String recursosDisponibles;

    public Sala(int i, String piemonte, int i1, int i2, String televisorLed) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEdificio() {
        return edificio;
    }

    public void setEdificio(String edificio) {
        this.edificio = edificio;
    }

    public int getNumeroSala() {
        return numeroSala;
    }

    public void setNumeroSala(int numeroSala) {
        this.numeroSala = numeroSala;
    }

    public int getCapacidadSala() {
        return capacidadSala;
    }

    public void setCapacidadSala(int capacidadSala) {
        this.capacidadSala = capacidadSala;
    }

    public String getRecursosDisponibles() {
        return recursosDisponibles;
    }


    public void setRecursosDisponibles(String recursosDisponibles) {
        this.recursosDisponibles = recursosDisponibles;
    }
}
