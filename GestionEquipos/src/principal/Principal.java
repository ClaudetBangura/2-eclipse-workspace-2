package principal;

import java.util.ArrayList;
import java.util.Scanner;

import modelo.Equipo;
import modelo.Jugador;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				
		Scanner sc = new Scanner(System.in);
		
		
		Equipo equipo1 = new Equipo("Diarrea","Brawlhalla");	
		
		Jugador jugador1 = new Jugador("Eleuterio", 20, 150);
		Jugador jugador2 = new Jugador("Petronila", 22, 200);
		Jugador jugador3 = new Jugador("Cucufato", 19, 100);
		
		Equipo equipo2 = new Equipo("Antavirus","Buscaminas");
		
		Jugador jugador4 = new Jugador("Agapito", 24, 180);
		Jugador jugador5 = new Jugador("Eustaquio", 21, 200);
		Jugador jugador6 = new Jugador("Mamerto", 20, 110);
		
		Equipo equipo3 = new Equipo("Trombosis","Mariokart");
		
		Jugador jugador7 = new Jugador("Menodora", 26, 180);
		Jugador jugador8 = new Jugador("Sinforosa", 18, 120);
		Jugador jugador9 = new Jugador("Gertrudis", 23, 160);
		
		equipo1.agregarJugador(jugador1);
		equipo1.agregarJugador(jugador2);
		equipo1.agregarJugador(jugador3);
		
		equipo2.agregarJugador(jugador4);
		equipo2.agregarJugador(jugador5);
		equipo2.agregarJugador(jugador6);
		
		equipo3.agregarJugador(jugador7);
		equipo3.agregarJugador(jugador8);
		equipo3.agregarJugador(jugador9);
		
		ArrayList<Equipo> equipos = new ArrayList<Equipo>();
		equipos.add(equipo1);
		equipos.add(equipo2);
		equipos.add(equipo3);
			
		menu(equipos, sc);
		sc.close();
	}
	
	public static void menu(ArrayList<Equipo> equipos, Scanner sc) 
	{
		int opcion = 0;
		
		while(opcion != 8)
		{
			System.out.println("----------MENU----------");
			System.out.println("1.Crear Equipo");
			System.out.println("2.Mostrar equipos y sus jugadores");
			System.out.println("3.Sumar puntos");
			System.out.println("4.Buscar jugadores");
			System.out.println("5.Añadir fecha de creación del equipo");
			System.out.println("6.Ordenar equipos(de mas antiguo a mas moderno)");
			System.out.println("7.Listar equipos y jugadores por fecha de creación");
			System.out.println("8. Ordena los ArrayList de jugadores por la edad");
			System.out.print("¿Que quieres hacer? ");
			opcion = Integer.parseInt(sc.nextLine());
			
			if(opcion < 1 || opcion > 8)
			{
				System.out.println("Error: elige entre 1 y 8");
			}
			
			switch(opcion)
			{
			case 1:
				crearEquipo(equipos, sc);
				break;
			case 2:
				mostrarEquipos(equipos, sc);
				break;
				
			case 3:
				sumarPuntos(equipos,sc);
				break;
			case 4: 
				//buscar jugadores
				break;
			case 5:
				//Añadir fecha de creación del equipo
				break;
			case 6:
				//ordenarEquipos(equipos, sc);
				break;
			case 7:
				//Listar equipos y jugadores por fecha de creación
				break;
			case 8:
				//Ordena los ArrayList de jugadores por la edad
				break;
			}
		}
	}
	
	
	public static void crearEquipo(ArrayList<Equipo> equipos, Scanner sc)
	{
		
		System.out.print("Introduce el nombre del equipo que vas a crear: ");
		String nombre = sc.nextLine();
		
		boolean existe = false;
		for (Equipo equipo : equipos) 
		{
			if (equipo != null && equipo.getNombre().equalsIgnoreCase(nombre)) 
			{
				existe = true;
				break;
			}
		}
		
		if (existe)
		{
			System.out.println("Ya existe un equipo con ese nombre");
		}
		
		else
		{
			System.out.print("Introduce el Juego");
			String nombreVideojuego = sc.nextLine();
			
			equipos.add(new Equipo(nombre,nombreVideojuego));
			System.out.println("Equipo añadido");
		}

		
	}
	
	public static void mostrarEquipos(ArrayList<Equipo> equipos, Scanner sc)
	{
		for (Equipo equipo : equipos) 
		{
			System.out.println("--- " + equipo.getNombre() + " (" + equipo.getNombreVideojuego() + ") ---");
			
			for (Jugador jugador : equipo.getJugadores())
			{
				System.out.println(jugador.getNombre() + ": " + jugador.getEdad() + " años, " + jugador.getPuntuacion() + " puntos");
			}
		}
	}

	public static void sumarPuntos(ArrayList<Equipo> equipos, Scanner sc)
	{
		System.out.print("Introduce el nombre de un equipo: ");
		String nombreEquipo = sc.nextLine();
		
		for(Equipo equipo : equipos)
		{
			if (equipo.getNombre().equalsIgnoreCase(nombreEquipo)) 
			{
				System.out.print("Nombre del jugador: ");
				String nombreJugador = sc.nextLine();
				
				for(Jugador jugador : equipo.getJugadores())
				{
					if (jugador.getNombre().equalsIgnoreCase(nombreJugador)) 
					{
						System.out.print("Puntos actuales: " + jugador.getPuntuacion() + "\nIntroduce los puntos que quieres sumar: ");
						int puntos = Integer.parseInt(sc.nextLine());
						
						jugador.setPuntuacion(jugador.getPuntuacion() + puntos);
						System.out.println("Puntos sumados. Total: " + jugador.getPuntuacion());
						return;
					}
				}
				
				System.out.println("Juagador no encontrado en este equipo");
				return;
			}
		}				
			System.out.println("Equipo no encontrado.");
	}

	public static void ordenarEquipos(ArrayList<Equipo> equipos, Scanner sc)
	{
		System.out.println("Equipos ordenados por fecha de creacion");
	}
}
