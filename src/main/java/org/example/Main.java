package org.example;

import org.w3c.dom.ls.LSOutput;

import java.security.spec.RSAOtherPrimeInfo;
import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Cliente Cliente = new Cliente("Ximena", "115246", "x@gmail.com", "Cl40#53c52", true, "4643885", LocalDate.of(1998, 11, 23), "Femenino");

        Cliente objetoClienteDos = new Cliente();
        objetoClienteDos.setNombre("Daniel Perea");
        objetoClienteDos.setDocumento("2541564");
        objetoClienteDos.setCorreo("k@gmail.com");
        objetoClienteDos.setDirección("Cra40#30-21");
        objetoClienteDos.setAfiliado(true);
        objetoClienteDos.setCelular("33102546985");
        objetoClienteDos.setCumpleaños(LocalDate.of(1998, 11, 23));
        objetoClienteDos.setGenero("Masculino");

        System.out.println(Cliente);
        System.out.println(objetoClienteDos);

        Pelicula Pelicula = new Pelicula("Pulp Fiction", "Accion", "120min", false, "Sobredosis de amor", "+18", true, "Ruso");

        Pelicula objetoPeliculaDos = new Pelicula();
        objetoPeliculaDos.setNombre("Pulp Fiction");
        objetoPeliculaDos.setGenero("Accion");
        objetoPeliculaDos.setDuracion("120min");
        objetoPeliculaDos.setEstreno(false);
        objetoPeliculaDos.setSinopsis("Sobredosis de amor");
        objetoPeliculaDos.setClasificacionEdad("+18");
        objetoPeliculaDos.setPromo(true);
        objetoPeliculaDos.setIdioma("Ruso");

        System.out.println(Pelicula);
        System.out.println(objetoPeliculaDos);

        Sala Sala = new Sala("6", "60", "3D", "45", "Disponible",true, "Estereo", false);

        Sala objetoSalaDos = new Sala();
        objetoSalaDos.setNumero("6");
        objetoSalaDos.setCapacidadTotal("60");
        objetoSalaDos.setTipo("3D");
        objetoSalaDos.setAsientosDisponibles("45");
        objetoSalaDos.setEstado("Disponible");
        objetoSalaDos.setAccesibilidad(true);
        objetoSalaDos.setTipoSonido("Estereo");
        objetoSalaDos.setPremium(false);

        System.out.println(Sala);
        System.out.println(objetoSalaDos);


        Asiento Asiento = new Asiento("1","A",true,true,"Preferencial","Limpia",true,false);

        Asiento objetoAsientoDos = new Asiento();
        objetoAsientoDos.setFila("1");
        objetoAsientoDos.setAsiento("A");
        objetoAsientoDos.setEsVIP(true);
        objetoAsientoDos.setDisponibilidad(true);
        objetoAsientoDos.setTipoComodidad("Preferencial");
        objetoAsientoDos.setRevisada("Limpia");
        objetoAsientoDos.setEsAccesible(true);
        objetoAsientoDos.setPromoCombo(false);

        System.out.println(Asiento);
        System.out.println(objetoAsientoDos);


        Reserva Reserva = new Reserva("001","Ximena","Pulp Fiction","1A",LocalDate.of(2025,9,25));

        Reserva objetoReservaDos = new Reserva();
        objetoReservaDos.setIdReserva("001");
        objetoReservaDos.setCliente("Ximena");
        objetoReservaDos.setPelicula("Pulp Fiction");
        objetoReservaDos.setAsiento("1A");
        objetoReservaDos.setFecha(LocalDate.of(2025,9,25));

        System.out.println(Reserva);
        System.out.println(objetoReservaDos);
    }




}
