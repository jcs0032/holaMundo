package PrimerPrograma;

import java.util.Scanner;
public class ej_random {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in); 
		
		int piensa;
		int intentos;
		int miNumero;
		
		piensa= (int)(Math.random() * 101);
		miNumero= -1;
		intentos= 0;
		while (miNumero != piensa){
			System.out.printf("Dame un numero entre 1 y 100");
			miNumero= sc.nextInt();
			if(piensa > miNumero)
				System.out.printf("El numero es meyor\n");
			else if (piensa < miNumero)
				System.out.printf("El numero es menor\n");
			intentos = intentos + 1;
		}
		sc.close();
		if(miNumero == piensa)
			System.out.printf("Has acertado!!!\nHas usado %s intentos", intentos);
		else
			System.out.printf("No has acertado!!!\nHas usado %s intentos", intentos);
		
	}			
}
