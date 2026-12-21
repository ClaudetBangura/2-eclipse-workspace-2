package principal;

import java.util.Scanner;

public class Principal3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Introduce la cantidad a extraer: ");
		int cantidad = Integer.parseInt(teclado.nextLine());
		
		try
		{
			sacarDinero(1000,cantidad);			
		}
		
		catch(SaldoNegativoException exception)
		{
			System.out.println(exception.getMessage());
		}
		
		finally
		{
			teclado.close();
		}

	}
	
	public static void sacarDinero(int saldo, double cantidad) throws SaldoNegativoException
	{
		saldo -= cantidad;
		
		if(saldo < 0)
		{
			throw new SaldoNegativoException(saldo);
		}
	}

}
