package modelo;
import java.util.*;

public class Alumno {
	
	private String nif;
	private String nombre;
	private Date fecha;
	private Ciclo ciclo;
	private boolean repetidor = false;
	
	
	public Alumno()
	{
		this.nif = nif;
		this.nombre = nombre;
		this.fecha = fecha;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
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


	public Date getFecha() {
		return fecha;
	}


	public void setFecha(Date fecha) {
		this.fecha = fecha;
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
