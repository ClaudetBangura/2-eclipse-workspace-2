package modelo;

import java.time.LocalDate;

public class Entrenamiento {
    private LocalDate fecha;
    private String nombreEjercicio;
    private int repeticiones;

    public Entrenamiento(LocalDate fecha, String nombreEjercicio, int repeticiones) {
        this.fecha = fecha;
        this.nombreEjercicio = nombreEjercicio;
        this.repeticiones = repeticiones;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getNombreEjercicio() {
        return nombreEjercicio;
    }

    public void setNombreEjercicio(String nombreEjercicio) {
        this.nombreEjercicio = nombreEjercicio;
    }

    public int getRepeticiones() {
        return repeticiones;
    }

    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }

    @Override
    public String toString() {
        return "Fecha: " + fecha + " | Ejercicio: " + nombreEjercicio + " | Repeticiones: " + repeticiones;
    }
}
