package org.example;
import java.time.LocalDate;

public class Cliente {

    private String nombre;
    private String documento;
    private String correo;
    private String dirección;
    private Boolean afiliado;
    private String celular;
    private LocalDate cumpleaños;
    private String genero;

    public Cliente() {
    }

    public Cliente(String nombre, String documento, String correo, String dirección, Boolean afiliado, String celular, LocalDate cumpleaños, String genero) {
        this.nombre = nombre;
        this.documento = documento;
        this.correo = correo;
        this.dirección = dirección;
        this.afiliado = afiliado;
        this.celular = celular;
        this.cumpleaños = cumpleaños;
        this.genero = genero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDirección() {
        return dirección;
    }

    public void setDirección(String dirección) {
        this.dirección = dirección;
    }

    public Boolean getAfiliado() {
        return afiliado;
    }

    public void setAfiliado(Boolean afiliado) {
        this.afiliado = afiliado;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public LocalDate getCumpleaños() {
        return cumpleaños;
    }

    public void setCumpleaños(LocalDate cumpleaños) {
        this.cumpleaños = cumpleaños;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombre='" + nombre + '\'' +
                ", documento='" + documento + '\'' +
                ", correo='" + correo + '\'' +
                ", dirección='" + dirección + '\'' +
                ", afiliado=" + afiliado +
                ", celular='" + celular + '\'' +
                ", cumpleaños='" + cumpleaños + '\'' +
                ", genero='" + genero + '\'' +
                '}';
    }
}