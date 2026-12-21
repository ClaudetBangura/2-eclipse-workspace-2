package modelo;

import java.time.LocalDate;
import java.util.Map;
import java.util.TreeMap;

public class ClienteTreeMap extends Persona {
    private LocalDate fechaAlta;
    private TreeMap<String, Entrenamiento> entrenamientos;
    private int contadorWod;

    public ClienteTreeMap(String dni, String nombre, LocalDate fechaAlta) {
        super(dni, nombre);
        this.fechaAlta = fechaAlta;
        entrenamientos = new TreeMap<>();
        this.contadorWod = 100;
    }

    public void anadirEntrenamiento(Entrenamiento entrenamiento) {
        String codigo = "WOD-" + contadorWod;
        entrenamientos.put(codigo, entrenamiento);
        contadorWod++;
    }

    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public Map<String, Entrenamiento> getEntrenamientos() {
        return entrenamientos;
    }

    @Override
    public void visualizar() {
        System.out.println("=== CLIENTE ===");
        System.out.println("DNI: " + getDni());
        System.out.println("Nombre: " + getNombre());
        System.out.println("Fecha de alta: " + fechaAlta);
        System.out.println("Entrenamientos realizados:");
        
        if (entrenamientos.isEmpty()) 
        {
            System.out.println("  Sin entrenamientos registrados.");
        } 
        
        
        else 
        {
            for (Map.Entry<String, Entrenamiento> entrada : entrenamientos.entrySet()) 
            {
                System.out.println("  [" + entrada.getKey() + "] -> " + entrada.getValue());
            }
        }
    }
}
