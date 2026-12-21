package alumnos;

public class NotaFueraDeRangoException extends Exception{

	public NotaFueraDeRangoException(double notaMedia) {
		super("La nota media esta fuera del rango de entre 1 y 10");
	}
}
