package modelo;

public class Jugador {
private	String nombre;
private	int edad;
private	int puntuacion;
	public Jugador(String nombre, int edad, int puntuacion) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.puntuacion = puntuacion;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getPuntuacion() {
		return puntuacion;
	}
	public void setPuntuacion(int puntuacion) {
		this.puntuacion = puntuacion;
	}
	public int sumarPuntos(int puntos) {
		
		this.puntuacion+= puntos;
				
		return this.puntuacion;
				
	}
	
	@Override
	public String toString() {
		return "Jugador [Nombre=" + nombre + ", edad=" + edad + ", puntuacion=" + puntuacion + "]";
	}
	

}
