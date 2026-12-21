package principal;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.Map;

import modelo.Cliente;
import modelo.ClienteTreeMap;
import modelo.Entrenamiento;

public class Main {

	public static void main(String[] args) {

		ClienteTreeMap cliente = new ClienteTreeMap("12345678A", "Antonio Lobato", LocalDate.of(2026, 1, 10));

		cliente.anadirEntrenamiento(new Entrenamiento(LocalDate.of(2026, 2, 1), "Sentadillas", 15));
		cliente.anadirEntrenamiento(new Entrenamiento(LocalDate.of(2026, 2, 3), "Flexiones", 20));
		cliente.anadirEntrenamiento(new Entrenamiento(LocalDate.of(2026, 2, 5), "Dominadas", 10));
		cliente.anadirEntrenamiento(new Entrenamiento(LocalDate.of(2026, 2, 5), "Dominadas", 14));
		
		System.out.println("--- DATOS INICIALES ---");
		cliente.visualizar();

		Iterator<Map.Entry<String, Entrenamiento>> it = cliente.getEntrenamientos().entrySet().iterator();
		while (it.hasNext()) 
		{
		    Map.Entry<String, Entrenamiento> entrada = it.next();
		    Entrenamiento ent = entrada.getValue();
		    ent.setFecha(ent.getFecha().plusDays(1));
		}

		System.out.println("\n--- DATOS TRAS SUMAR 1 DÍA A LAS FECHAS ---");
		cliente.visualizar();

		Iterator<Map.Entry<String, Entrenamiento>> itCodEnt = cliente.getEntrenamientos().entrySet().iterator();
		while (itCodEnt.hasNext()) 
		{
			System.out.println(itCodEnt.next().getKey());
		}

		System.out.println("\n====");
		Iterator<Map.Entry<String, Entrenamiento>> itCodEntAlReves = cliente.getEntrenamientos();/*.descendingMap().entrySet().iterator();*/
		
		while (itCodEntAlReves.hasNext()) 
		{
			System.out.println(itCodEntAlReves.next().getKey());
		}
	}
}
