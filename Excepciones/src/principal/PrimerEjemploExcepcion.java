package principal;

import java.util.Scanner;

public class PrimerEjemploExcepcion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner teclado = new Scanner(System.in);
		int[] arrayInt = new int[3];
		
		System.out.println("Introduce un numero entero comprendido entre 0 y 2");
		
		try 
		{
			int numero = Integer.parseInt(teclado.nextLine());
			arrayInt[numero] = numero;
			System.out.println("Despues de: arrayInt[numero]=numero; ");
		}

		catch(NumberFormatException exception)
		{
			System.out.println("catch: El texto NO es un entero valido");
		}
		
		catch(ArrayIndexOutOfBoundsException exception)
		{
			System.out.println("catch: El numero introducido no esta comprendido entre 0 y 2");
		}
		
		catch(Exception excepcion)
		{
			System.out.println("ERROR.");
		}
		
		finally
		{
			teclado.close();
		}
		
		System.out.println("Fin");
	}

}
