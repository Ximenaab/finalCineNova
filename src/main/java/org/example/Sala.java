package org.example;

public class Sala {
    private String numero;
    private String capacidadTotal;
    private String tipo; //HD, ,3D, 5D
    private String asientosDisponibles;
    private String estado; //limpieza, fuera de servicio, disponible
    private Boolean accesibilidad; //silla ruedas
    private String tipoSonido;
    private Boolean premium;

    public Sala() {
    }

    public Sala(String numero, String capacidadTotal, String tipo, String asientosDisponibles, String estado, Boolean accesibilidad, String tipoSonido, Boolean premium) {
        this.numero = numero;
        this.capacidadTotal = capacidadTotal;
        this.tipo = tipo;
        this.asientosDisponibles = asientosDisponibles;
        this.estado = estado;
        this.accesibilidad = accesibilidad;
        this.tipoSonido = tipoSonido;
        this.premium = premium;
    }

    public String getNumero(){
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCapacidadTotal() {
        return capacidadTotal;
    }

    public void setCapacidadTotal(String capacidadTotal) {
        this.capacidadTotal = capacidadTotal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getAsientosDisponibles() {
        return asientosDisponibles;
    }

    public void setAsientosDisponibles(String asientosDisponibles) {
        this.asientosDisponibles = asientosDisponibles;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Boolean getAccesibilidad() {
        return accesibilidad;
    }

    public void setAccesibilidad(Boolean accesibilidad) {
        this.accesibilidad = accesibilidad;
    }

    public String getTipoSonido() {
        return tipoSonido;
    }

    public void setTipoSonido(String tipoSonido) {
        this.tipoSonido = tipoSonido;
    }

    public Boolean getPremium() {
        return premium;
    }

    public void setPremium(Boolean premium) {
        this.premium = premium;
    }

    @Override
    public String toString() {
        return "Sala{" +
                "numero='" + numero + '\'' +
                ", capacidadTotal='" + capacidadTotal + '\'' +
                ", tipo='" + tipo + '\'' +
                ", asientosDisponibles='" + asientosDisponibles + '\'' +
                ", estado='" + estado + '\'' +
                ", accesibilidad='" + accesibilidad + '\'' +
                ", tipoSonido='" + tipoSonido + '\'' +
                ", premium=" + premium +
                '}';


    }
}
