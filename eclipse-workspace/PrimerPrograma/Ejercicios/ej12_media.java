/**
 * Entrada
 * hay alumno?
 * pedir edad
 *
 *Proceso
 *acumular edad: sumaE = sumaE + 
 *
 *Resultados
 *media
 */
public class ej12_media {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
	}
		int numeroAlumnos;
		int de18, de19, me18, ma19;
		int edad;
		int sumaEdades;
		double media;
		String seguir;
		
		do{
		System.out.printf("Hay algún alumno?");
		seguir= tc.nextLine();
		sumaEdades= 0;
		numeroAlumnos= 0;
		de18= de 19= me18= ma19 = 0;
		
		
		if(seguir.equalsIgnoreCase("si")){
			System.out.printf("Edad: ");
			edad= sc.nextInt();
			numeroAlumnos**;
			
			sumaEdades= sumaEdades + edad;
			
			sc.nextLine(;)
			System.out.printf("Hay mas alumno?");
			seguir= tc.nextLine();
			
		while(seguir.equalsIgnoreCase("si"));
			
		}
		media= (double) sumaEdades / numeroAlumnos;
		System.out.printf("la media de edad es: %f, media)
	}

}
