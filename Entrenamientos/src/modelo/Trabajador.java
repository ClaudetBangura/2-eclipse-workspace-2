package modelo;

public abstract class Trabajador extends Persona {

	private String usuario;
	private String contrasena;
	private Cargo cargo;
	
	public Trabajador(String dni, String nombre) {
		super(dni, nombre);
		// TODO Auto-generated constructor stub
	}

	public Trabajador(String dni, String nombre, String usuario, String contrasena, Cargo cargo) {
		super(dni, nombre); 
		this.usuario = usuario;
		this.contrasena = contrasena;
		this.cargo = cargo;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	@Override
	public String toString() {
		return "Trabajador [usuario=" + usuario + ", contrasena=" + contrasena + ", cargo=" + cargo + "]";
	}
	
	@Override
	public abstract void visualizar();


}
