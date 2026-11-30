package principal;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Personaje[] personaje = new Personaje[3];
		
		personaje[0] = new Soldado("Antonio Lobato", 5, 55,"lanza", 0);
		personaje[1] = new Mago("Antonio Lobato", 5, 55, 10, Ataque.FUEGO);
		personaje[2] = new Campesino ("Antonio Lobato", 5, 55, "hoz", 20);
		
		
		/*Personaje personaje=new Personaje("Antonio Lobato", 5, 55);
		personaje.presentarse();	
		
		Mago mago = new Mago("Antonio Lobato", 5, 55, 10, Ataque.FUEGO);
		mago.play();
		mago.presentarse();
		
		Soldado soldado = new Soldado("Antonio Lobato", 5, 55, "lanza", 35);
		soldado.play();
		//soldado.recibirDanio();
		
		Campesino campesino = new Campesino ("Antonio Lobato", 5, 55, "hoz", 20);
		campesino.play();
		campesino.venderCosecha();^
		*/
		
		
	}

}