package dominio;

import java.io.Serializable;

public class Videojuego implements Serializable {
    
    private String titulo;
    private String plataforma;
    private int puntuacion;
    private int horasJugadas;

    public Videojuego() {
    }

    public Videojuego(String titulo, String plataforma, int puntuacion, int horasJugadas) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.puntuacion = puntuacion;
        this.horasJugadas = horasJugadas;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public int getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public int getHorasJugadas() {
        return horasJugadas;
    }

    public void setHorasJugadas(int horasJugadas) {
        this.horasJugadas = horasJugadas;
    }

    public String mostrarFicha() {
        return "Título: " + titulo + " // Plataforma: " + plataforma + " // Puntuación: " + puntuacion + " // Horas: " + horasJugadas;
    }

    @Override
    public String toString() {
        return mostrarFicha();
    }
}