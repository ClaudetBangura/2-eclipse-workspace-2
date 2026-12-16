package modelo;

public class ProfesorHM {
	private int grado;
	private String nombre;
	
	
	public ProfesorHM(int grado, String nombre) {
		super();
		this.grado = grado;
		this.nombre = nombre;
	}
	
	public int getGrado() {
		return grado;
	}
	public void setGrado(int grado) {
		this.grado = grado;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	@Override
	public String toString() {
		return "ProfesorHM [grado=" + grado + ", nombre=" + nombre + "]";
	}
	

	
}
