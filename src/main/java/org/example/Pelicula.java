package org.example;

public class Pelicula {
    private  String nombre;
    private  String genero;
    private  String duracion;
    private  Boolean estreno;
    private  String sinopsis;
    private  String clasificacionEdad;
    private  Boolean promo;
    private  String idioma;


    public Pelicula() {
    }

    public Pelicula(String nombre, String genero, String duracion, Boolean estreno, String sinopsis, String clasificacionEdad, Boolean promo, String idioma) {
        this.nombre = nombre;
        this.genero = genero;
        this.duracion = duracion;
        this.estreno = estreno;
        this.sinopsis = sinopsis;
        this.clasificacionEdad = clasificacionEdad;
        this.promo = promo;
        this.idioma = idioma;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getDuracion() {
        return duracion;
    }

    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    public Boolean getEstreno() {
        return estreno;
    }

    public void setEstreno(Boolean estreno) {
        this.estreno = estreno;
    }

    public String getSinopsis() {
        return sinopsis;
    }

    public void setSinopsis(String sinopsis) {
        this.sinopsis = sinopsis;
    }

    public String getClasificacionEdad() {
        return clasificacionEdad;
    }

    public void setClasificacionEdad(String clasificacionEdad) {
        this.clasificacionEdad = clasificacionEdad;
    }

    public Boolean getPromo() {
        return promo;
    }

    public void setPromo(Boolean promo) {
        this.promo = promo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    @Override
    public String toString() {
        return "Pelicula{" +
                "nombre='" + nombre + '\'' +
                ", genero='" + genero + '\'' +
                ", duracion='" + duracion + '\'' +
                ", estreno=" + estreno +
                ", sinopsis='" + sinopsis + '\'' +
                ", clasificacionEdad='" + clasificacionEdad + '\'' +
                ", promo=" + promo +
                ", idioma='" + idioma + '\'' +
                '}';
    }
}
