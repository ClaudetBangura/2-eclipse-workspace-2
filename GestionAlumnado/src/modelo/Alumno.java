package modelo;
import java.util.*;

public class Alumno {
	
	private String nif;
	private String nombre;
	//private LocalDate fechaNacimiento;
	private Ciclo ciclo;
	private boolean repetidor = false;
	
	
	public Alumno(String nif, String nombre, Ciclo ciclo, boolean repetidor)
	{
		this.nif = nif;
		this.nombre = nombre;
		/*this.fechaNacimiento = fechaNacimiento;*/
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}


	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", ciclo=" + ciclo + ", repetidor=" + repetidor + "]";
	}


	public String getNif() {
		return nif;
	}


	public void setNif(String nif) {
		this.nif = nif;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public Ciclo getCiclo() {
		return ciclo;
	}


	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}


	public boolean isRepetidor() {
		return repetidor;
	}


	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}
	
	

}
