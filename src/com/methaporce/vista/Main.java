package com.methaporce.vista;

import com.methaporce.modelo.GestorPelicula;
import com.methaporce.modelo.Pelicula;


public class Main {
         //Se crea la lista con las peliculas (Id, Pelicula y su Estatus)
    public static void main(String[] args) {

        GestorPelicula gestor = new GestorPelicula();

        Pelicula pelicula1 = new Pelicula(1, "Transformers", false);

        Pelicula pelicula2 = new Pelicula(2,"Avengers Doomsday", false);

        Pelicula pelicula3 = new Pelicula(3, "Spiderman Brand New Day", false);


        gestor.agregarPelicula(pelicula1);
        gestor.agregarPelicula(pelicula2);
        gestor.agregarPelicula(pelicula3);


        // Se Borra la Pelicula con el Id 1
        gestor.eliminarPelicula(1);

        // Se Cambia o marca el estatus de la Pelicula
        gestor.marcarPeliculaComoDisponible(2);


        //Se imprimen las Peliculas no disponibles
        System.out.println("Peliculas no disponibles");

        for (Pelicula pelicula :
                gestor.obtenerPeliculasNoDisponibles()) {

            System.out.println(pelicula);
        }
    }

}