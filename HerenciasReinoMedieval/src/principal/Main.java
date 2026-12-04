package principal;

import java.util.ArrayList;

import modelo.Ataque;
import modelo.Campesino;
import modelo.Mago;
import modelo.Personaje;
import modelo.Soldado;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Personaje[] personaje = new Personaje[3];	
		
		ArrayList<Personaje> personajesAL = new ArrayList<Personaje>(); 
		
		/*Personaje soldado = new Soldado("Universal", 5, 55, "lanza" , 10);
		soldado.play();
		soldado.metodoSoloPersonaje();
		//soldado.mejorarArmadura();	
		 */
		
		
		for(int i = 0; i < 4; i++)
		{
			personajesAL.add(new Campesino("Campesino-" + i, 5, 55, "hoz", 20));
			
		}

		
		for(int i = 0; i < personajesAL.size(); i++)
		{
			
			if(personajesAL.get(i) != null)
			{
				personajesAL.get(i).presentarse();
			}
			else
			{
				System.out.println("Es null");
			}
			
		}
		
		rellenarArray(personaje);
		recorrerArray(personaje);
		System.out.println("Numero de personajes creados: " + Personaje.getNumeroPersonaje());
	}
		public static void rellenarArray(Personaje[] personaje)
		{
			personaje[0] = new Soldado("Antonio Lobato", 5, 55,"lanza", 0);
			personaje[1] = new Mago("Antonio Lobato", 5, 55, 10, Ataque.FUEGO);
			personaje[2] = new Campesino ("Antonio Lobato", 5, 55, "hoz", 20);
		}
		
		public static void recorrerArray(Personaje[] personaje)
		{
			for(int i = 0; i < personaje.length; i++) 
			{
				if(personaje[i] != null && personaje[i]instanceof Campesino) 
				{
					personaje[i].presentarse();
				}
			}
		}
			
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
		campesino.venderCosecha();
		*/		
		
	}

