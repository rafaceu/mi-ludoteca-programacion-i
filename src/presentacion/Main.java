package presentacion;

import dominio.Ludoteca;
import dominio.VideojuegoRol;

public class Main {
    public static void main(String[] args) {
        Ludoteca miLudoteca = new Ludoteca();
        String fichero = "ludoteca.dat";

        miLudoteca.cargarFichero(fichero);

        miLudoteca.añadir(new VideojuegoRol("GTA VI", "PC", 10, 120, 50));
        miLudoteca.añadir(new VideojuegoRol("Fortnite", "PS5", 9, 100, 30));

        System.out.println("===LISTA DE VIDEOJUEGOS===");
        miLudoteca.listar();

        System.out.println("\nPuntuación media: " + miLudoteca.calcularPuntuacionMedia());

        System.out.println("===VIDEOJUEGO MEJOR VALORADO===");
        System.out.println(miLudoteca.obtenerMejorValorado().toString());

        miLudoteca.guardarFichero(fichero);
    }
}