package principal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.TreeMap;

import modelo.ProfesorHM;

public class PrincipalProfesorHM {

	public static void main(String[] args) {
		
		HashMap<String, ProfesorHM> profesor = new HashMap<>();
		
		ProfesorHM profe1 = new ProfesorHM(1, "Juan");
		ProfesorHM profe2 = new ProfesorHM(2, "Aurelio");
		
		profesor.put("Juan", profe1);
		profesor.put("Aurelio", profe2);
		
		System.out.println(profesor.isEmpty());
		System.out.println("Despues de borrar queda esto: ");
		
		Iterator<Map.Entry<String, ProfesorHM>> itProfesoresH = profesor.entrySet().iterator();
		while (itProfesoresH.hasNext()) 
		{
			Entry<String, ProfesorHM> nombreProfesor = itProfesoresH.next();
			String nombre = nombreProfesor.getKey();
			ProfesorHM profesor1 = nombreProfesor.getValue();
			System.out.println(profesor1 + "\n********");
		}
		

		TreeMap<String, ProfesorHM> profesoresT = new TreeMap<>(profesor);
		System.out.println("Visualizo el TreeMap ************");
		

		Iterator<Map.Entry<String, ProfesorHM>> itProfesoresT = profesoresT.entrySet().iterator();
		while (itProfesoresT.hasNext()) 
		{

			Map.Entry<String, ProfesorHM> nombreProfesor = itProfesoresT.next();
			String nombre = nombreProfesor.getKey();
			ProfesorHM profesor2 = nombreProfesor.getValue();
			
			if (profesor2 != null) 
			{
				profesor2.setGrado(profesor2.getGrado() + 100);
			}
			System.out.println(profesor2 + "\n******");
		}
		
		TreeMap<String, ProfesorHM> profesoresTInverso = new TreeMap<>(Collections.reverseOrder());
}
	
}
