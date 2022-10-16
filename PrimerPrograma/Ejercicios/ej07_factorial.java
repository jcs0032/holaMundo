import java.util.Scanner;

// n!, n > 0 -->> 1 * 2 * 3 * ... * (n - 2) * (n - 1) * n
// n! , n = 0 -->> 1
public class ej07_factorial {
	public static void main(String[] args) {
		Scanner sc= new Scanner (System.in);
		int n; // >= 0
		int temp;
		
		int resultado;
		
		n= 4;
		temp= n;
		resultado= 1;
		while (n > 0) {
			resultado= resultado * n;
			n--;
		}
		n= temp;
		System.out.printf("%s!= %s", n, resultado);
	
	}
 }
