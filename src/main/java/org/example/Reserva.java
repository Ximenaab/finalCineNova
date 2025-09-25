package org.example;

import java.time.LocalDate;

public class Reserva {
    private String idReserva;
    private String cliente;
    private String pelicula;
    private String asiento;
    private  LocalDate fecha;

    public Reserva() {
    }

    public Reserva(String idReserva, String cliente, String pelicula, String asiento, LocalDate fecha) {
        this.idReserva = idReserva;
        this.cliente = cliente;
        this.pelicula = pelicula;
        this.asiento = asiento;
        this.fecha = fecha;
    }

    public String getIdReserva() {
        return idReserva;
    }

    public void setIdReserva(String idReserva) {
        this.idReserva = idReserva;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Reserva{" +
                "idReserva='" + idReserva + '\'' +
                ", cliente='" + cliente + '\'' +
                ", pelicula='" + pelicula + '\'' +
                ", asiento='" + asiento + '\'' +
                ", fecha=" + fecha +
                '}';
    }
}
