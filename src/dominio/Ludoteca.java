package dominio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;

public class Ludoteca implements Serializable {
    
    private ArrayList<Videojuego> videojuegos;

    public Ludoteca() {
        this.videojuegos = new ArrayList<>();
    }

    public void añadir(Videojuego videojuego) {
        videojuegos.add(videojuego);
    }

    public void listar() {
        if (videojuegos.isEmpty()) {
            System.out.println("La ludoteca está vacía.");
        } else {
            for (Videojuego v : videojuegos) {
                System.out.println(v.toString());
            }
        }
    }

    public Videojuego buscarPorTitulo(String titulo) {
        for (Videojuego v : videojuegos) {
            if (v.getTitulo().equalsIgnoreCase(titulo)) {
                return v;
            }
        }
        return null;
    }

    public double calcularPuntuacionMedia() {
        if (videojuegos.isEmpty()) {
            return 0.0;
        }
        
        int suma = 0;
        for (Videojuego v : videojuegos) {
            suma += v.getPuntuacion();
        }
        return (double) suma / videojuegos.size();
    }

    public Videojuego obtenerMejorValorado() {
        if (videojuegos.isEmpty()) {
            return null;
        }

        Videojuego mejor = videojuegos.get(0);
        for (Videojuego v : videojuegos) {
            if (v.getPuntuacion() > mejor.getPuntuacion()) {
                mejor = v;
            }
        }
        return mejor;
    }

    public void guardarFichero(String nombreFichero) {
        

    public void cargarFichero(String nombreFichero) {
        