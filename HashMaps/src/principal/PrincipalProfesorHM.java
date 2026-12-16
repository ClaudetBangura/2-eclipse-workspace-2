package principal;

import java.util.HashMap;
import java.util.Map.Entry;
import java.util.*;

import modelo.ProfesorHM;


public class PrincipalProfesorHM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		HashMap<String,ProfesorHM> profesor = new HashMap<>();
		
		ProfesorHM profe1 = new ProfesorHM(1,"Juan");
		ProfesorHM profe2 = new ProfesorHM(2,"Aurelio");
		//ProfesorHM profe3 = new ProfesorHM(3,null);
		//ProfesorHM profe4 = null;
		
		profesor.put("Juan", profe1);
		profesor.put("Aurelio", profe2);
		//profesor.put("Aurelio", profe3);
		//profesor.put("Cucufato", profe4);
		
		System.out.println(profesor.isEmpty());
		System.out.println("Despues de borrar queda esto: ");
		
		Iterator<Map.Entry<String,ProfesorHM>> itProfesoresH = profesor.entrySet().iterator();
		while(itProfesoresH.hasNext()) 
		{
			Entry<String, ProfesorHM> nombreProfesor=itProfesoresH.next();
			String nombre= nombreProfesor.getKey();
			ProfesorHM profesor1 = nombreProfesor.getValue();
			System.out.println(profesor1 +"\n********");
		}

	}

}
