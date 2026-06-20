package com.methaporce.modelo;

import java.util.ArrayList;
import java.util.List;

public class GestorPelicula {

    private List<Pelicula> peliculas;

    //Contructor  se crea una lista vacía.
    public GestorPelicula() {
        peliculas = new ArrayList<>();
    }

   // para agregar Peliculas a la lista.
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);

    }

    // para eliminar peliculas (por ID) de la Lista.
    public void eliminarPelicula(int id) {
        peliculas.removeIf(pelicula -> pelicula.getId() == id);
    }


    // Para obtener todaa las Peliculas.
    public List<Pelicula> obtenerPeliculas() {
        return peliculas;
    }
    // Para obtener solo las peliculas disponibles.
    public List<Pelicula> obtenerPeliculasDisponibles() {
        List<Pelicula> disponibles = new ArrayList<>();

        for (Pelicula pelicula : peliculas) {
            if (pelicula.isDisponible()) {
                disponibles.add(pelicula);
            }
        }
        return  disponibles;
}

    // Para obtener solo las peliculas que no estan disponibles.
    public List<Pelicula>  obtenerPeliculasNoDisponibles() {

        List<Pelicula> noDisponibles = new ArrayList<>();

        for (Pelicula pelicula : peliculas) {
            if (!pelicula.isDisponible()) {
                noDisponibles.add(pelicula);
            }
        }
        return noDisponibles;
    }

    // Marcar Disponibles.
    public void marcarPeliculaComoDisponible(int id) {
        for (Pelicula pelicula : peliculas) {
            if (pelicula.getId() == id) {
                pelicula.setDisponible(true);
            break;
            }
        }
    }
}

