package modelo;

import java.time.LocalDate;

public abstract class Cliente extends Persona {

	private LocalDate fechaDeAlta; 
	private Entrenamiento entenamiento;
	
	public Cliente(String dni, String nombre) {
		super(dni, nombre);
		// TODO Auto-generated constructor stub
	}

	public Cliente(String dni, String nombre, LocalDate fechaDeAlta, Entrenamiento entenamiento) {
		super(dni, nombre);
		this.fechaDeAlta = fechaDeAlta;
		this.entenamiento = entenamiento;
	}

	public LocalDate getFechaDeAlta() {
		return fechaDeAlta;
	}

	public void setFechaDeAlta(LocalDate fechaDeAlta) {
		this.fechaDeAlta = fechaDeAlta;
	}

	public Entrenamiento getEntenamiento() {
		return entenamiento;
	}

	public void setEntenamiento(Entrenamiento entenamiento) {
		this.entenamiento = entenamiento;
	}

	@Override
	public String toString() {
		return "Cliente [fechaDeAlta=" + fechaDeAlta + ", entenamiento=" + entenamiento + "]";
	}

	@Override
	public abstract void visualizar();
	
}
