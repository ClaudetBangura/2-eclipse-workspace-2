package modelo;

import java.util.ArrayList;

public class Equipo {
	
	private String nombre;
	private String nombreVideojuego;
	ArrayList<Jugador> jugadores = new ArrayList<Jugador>();
	
	public Equipo(String nombre, String nombreVideojuego, ArrayList<Jugador> jugadores) {
		super();
		this.nombre = nombre;
		this.nombreVideojuego = nombreVideojuego;
		this.jugadores = jugadores;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombreVideojuego() {
		return nombreVideojuego;
	}

	public void setNombreVideojuego(String nombreVideojuego) {
		this.nombreVideojuego = nombreVideojuego;
	}

	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}
	
	public void agregarJugador(Jugador jugador)
	{
		jugadores.add(jugador);
	}
	
	
	
	
	

}
