package org.example;

public class Asiento {

    private String fila;
    private String asiento;
    private Boolean esVIP;
    private Boolean disponibilidad;
    private String tipoComodidad;
    private String revisada;
    private Boolean esAccesible;
    private Boolean promoCombo;

    public Asiento() {
    }

    public Asiento(String fila, String asiento, Boolean esVIP, Boolean disponibilidad, String tipoComodidad, String revisada, Boolean esAccesible, Boolean promoCombo) {
        this.fila = fila;
        this.asiento = asiento;
        this.esVIP = esVIP;
        this.disponibilidad = disponibilidad;
        this.tipoComodidad = tipoComodidad;
        this.revisada = revisada;
        this.esAccesible = esAccesible;
        this.promoCombo = promoCombo;
    }

    public String getFila() {
        return fila;
    }

    public void setFila(String fila) {
        this.fila = fila;
    }

    public String getAsiento() {
        return asiento;
    }

    public void setAsiento(String asiento) {
        this.asiento = asiento;
    }

    public Boolean getEsVIP() {
        return esVIP;
    }

    public void setEsVIP(Boolean esVIP) {
        this.esVIP = esVIP;
    }

    public Boolean getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(Boolean disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    public String getTipoComodidad() {
        return tipoComodidad;
    }

    public void setTipoComodidad(String tipoComodidad) {
        this.tipoComodidad = tipoComodidad;
    }

    public String getRevisada() {
        return revisada;
    }

    public void setRevisada(String revisada) {
        this.revisada = revisada;
    }

    public Boolean getEsAccesible() {
        return esAccesible;
    }

    public void setEsAccesible(Boolean esAccesible) {
        this.esAccesible = esAccesible;
    }

    public Boolean getPromoCombo() {
        return promoCombo;
    }

    public void setPromoCombo(Boolean promoCombo) {
        this.promoCombo = promoCombo;
    }

    @Override
    public String toString() {
        return "Asiento{" +
                "fila='" + fila + '\'' +
                ", asiento='" + asiento + '\'' +
                ", esVIP=" + esVIP +
                ", disponibilidad=" + disponibilidad +
                ", tipoComodidad='" + tipoComodidad + '\'' +
                ", revisada='" + revisada + '\'' +
                ", esAccesible=" + esAccesible +
                ", promoCombo=" + promoCombo +
                '}';
    }
}
