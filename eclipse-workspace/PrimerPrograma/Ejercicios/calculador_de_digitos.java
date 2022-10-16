import java.util.Scanner;

public class calculador_de_digitos {
	public static void main(String[] args) {
		Scanner sc= new Scanner (System.in);
		
		int digitos;
		int n;
		int temp;
		
		System.out.printf("Da el numero");
		n= tc.nextInt();
		temp=n;
		digitos= 1;
		while(n>0) {
			n= n/10;
			digitos++;
		}
		System.out.printf("El numero %s tiene %d digitos", n, digitos);
		
	}

}
