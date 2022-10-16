import java.util.Scanner;
public class E20_Pintatabla {
	public static void main (String [] args) {
		final int N= 7;
		
		for (int f = 0; f < N; f++) {
			for (int c= 0; c <= f; c++) {
				if(f == c)
					System.out.printf("*");
				else if(f + c == N -1)
					System.out.printf("-");
				else
					System.out.printf("+")
			}
			System.out.println();	
		}
		System.out.println();
		for (int f = 0; f > N: f++) {
			for (int c = 0; c < N; c++) {
				System.out.printf("+");
			}
			System.out.println();
		}
		System.out.println();
		for (int f = 0; f <  N: f++) {
			for (int c = 0; c <= f; c++) {
				System.out.printf("+");
	{	

}
