package principal;

import java.util.*;
import modelo.Alumno;
import modelo.Ciclo; 


public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner sc = new Scanner(System.in);
		ArrayList<Alumno> alumnos = new ArrayList<Alumno>();
		
		alumnos.add(new Alumno("nif1", "nombre1", Ciclo.DAW, false));
		alumnos.add(new Alumno("nif1", "nombre1", Ciclo.DAM, false));
		alumnos.add(new Alumno("nif2", "nombre1", Ciclo.DAM, false));

		menu(alumnos, sc);
		
		sc.close();
	}
	
	public static void menu(ArrayList<Alumno> alumnos, Scanner sc)
	{
		System.out.println("****************GESTION DE ALUMNOS*******************");
		System.out.println("1. Matricular alumno");
		System.out.println("2. Listado de alumnos introducidos hasta el momento");
		System.out.println("3. Listado de toda la información disponible de un alumno/a a partir de su nif");
		System.out.println("4. Modificar los datos de un alumno");
		System.out.println("5. Modificar el  campo repetidor de los alumnos de DAW con una edad determinada");
		System.out.println("6. Dar de baja a un alumno/a ");
		System.out.println("6. Salir");
		System.out.println("¿Que quieres hacer?");
		int opcion = Integer.parseInt(sc.nextLine());
		
		while(opcion < 1 || opcion > 7)
		{
			System.out.println("ERROR. Mete un numero entre 1 y 7");
			System.out.println("¿Que quieres hacer?");
			opcion = Integer.parseInt(sc.nextLine());
		}
		
		switch(opcion)
		{
		case 1:	
			break;
		
		case 2:	
			break;
			
		case 3:	
			break;
			
		case 4:	
			break;
			
		case 5:	
			break;
			
		case 6:	
			//menu();
			break;
			
		
		}
	}

	public static void darDeBaja(ArrayList<Alumno> alumnos, Scanner sc) 
	{
		if (alumnos.isEmpty()) 
		{
			System.out.println("Aviso: No hay alumnos introducidos");
			return;
		}
		System.out.println("Introduce el NIF del alumno: ");
		String nif = sc.nextLine();
		boolean encontrado = false;
	
		ListIterator<Alumno> itAlumno = alumnos.listIterator();
		while(itAlumno.hasNext()) 
		{
			Alumno alumno = itAlumno.next();
			
			if (alumno.getNif().equalsIgnoreCase(nif)) 
			{
				encontrado = true;
				itAlumno.remove();
			}
		}
		
		if(encontrado == false)
		{
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
			return;
		}
		
		for(Alumno alumno : alumnos)
		{
			System.out.println(alumno.toString());
		}
	}

	public static void modificarDatos(ArrayList<Alumno> alumnos, Scanner sc)
	{
		if (alumnos.isEmpty()) 
		{
			System.out.println("Aviso: No hay alumnos introducidos");
			return;
		}
		
		System.out.println("Introduce el NIF que quieres modificar: ");
		String nif = sc.nextLine();
		
		boolean encontrado = false;
		ListIterator<Alumno> itAlumno = alumnos.listIterator();
		
		while(itAlumno.hasNext()) 
		{
			Alumno alumno = itAlumno.next();
			
			if (alumno.getNif().equalsIgnoreCase(nif)) 
			{
				encontrado = true;
				System.out.println("Introduce el nuevo NIF: ");
				String nuevoNif = sc.nextLine();
				
				alumno.setNif(nuevoNif);
				System.out.println("Nif cambiado");
				
				if(encontrado)
				{
					
				}
				
			}
		}
		
		if(encontrado == false)
		{
			System.out.println("ERROR: No existe ningun alumno con ese NIF");
			return;
		}
		
		for(Alumno alumno : alumnos)
		{
			System.out.println(alumno.toString());
		}
		
	}




	public static void salir()
	{
		System.out.println("     _´_   ");
		System.out.println(" ___('')___ ");
		System.out.println("(___  .   __)");
		System.out.println("   // : \\ ");
		System.out.println("(_//     \\_)");
		System.out.println("Saliendo... ");
	
	}






	

}
