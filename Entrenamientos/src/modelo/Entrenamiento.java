package modelo;

import java.time.LocalDate;

public abstract class Entrenamiento extends Cliente {	
	
	private LocalDate fechaEntrenamiento;	
	private String nombreEj;
	private int repeticiones;
	
	

	public Entrenamiento(String dni, String nombre) {
		super(dni, nombre);
		// TODO Auto-generated constructor stub
	}



	public Entrenamiento(String dni, String nombre, LocalDate fechaEntrenamiento, String nombreEj, int repeticiones) {
		super(dni, nombre);
		this.fechaEntrenamiento = fechaEntrenamiento;
		this.nombreEj = nombreEj;
		this.repeticiones = repeticiones;
	}



	public LocalDate getFechaEntrenamiento() {
		return fechaEntrenamiento;
	}



	public void setFechaEntrenamiento(LocalDate fechaEntrenamiento) {
		this.fechaEntrenamiento = fechaEntrenamiento;
	}



	public String getNombreEj() {
		return nombreEj;
	}



	public void setNombreEj(String nombreEj) {
		this.nombreEj = nombreEj;
	}



	public int getRepeticiones() {
		return repeticiones;
	}



	public void setRepeticiones(int repeticiones) {
		this.repeticiones = repeticiones;
	}



	@Override
	public String toString() {
		return "Entrenamiento [fechaEntrenamiento=" + fechaEntrenamiento + ", nombreEj=" + nombreEj + ", repeticiones="
				+ repeticiones + "]";
	}
	
	@Override
	public abstract void visualizar();

}
