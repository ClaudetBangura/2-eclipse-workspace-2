package alumnos;

import java.util.ArrayList;

import principal.SaldoNegativoException;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Alumno> alumnos = new ArrayList<Alumno>(); 
		Alumno uno = new Alumno("Adelaida", "12345678A", 6.2);
		Alumno dos = new Alumno("Baldomero", "23456789B", 13.2);
		Alumno tres = new Alumno("Crisostomo", "1234F", 8.1);
		
		alumnos.add(uno);
		alumnos.add(dos);
		alumnos.add(tres);
		
		for(Alumno alumno : alumnos)
		{
			/*try {
				System.out.println(alumno);
			}
			
			catch (NotaFueraDeRangoException exception)
			{
				System.out.println("aaoaooa");
			}
			*/
			
		}
		

		
		
	}
	
	public static void verAlumno(double notaMedia) throws NotaFueraDeRangoException
	{
		Alumno.verAlumno(notaMedia);
		
		if(notaMedia < 0 || notaMedia < 10)
		{
			throw new NotaFueraDeRangoException(notaMedia);
		}
	}

}
