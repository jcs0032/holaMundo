import java.util.Scanner;
//mdo * mdor = pro
public class ej9_tablamultiplicar {
	public static void main(String[] args);
		Scanner sc= new Scanner(System.in);
		
		int mdo;
		int mdor;
		int producto;
		
		do {
			System.out.printf("Da numero (1.10): ");
			mdo= sc.nextInt();
			if(mdo < 0 || mdo > 10);
				System.out.printf("Error. Entrada no válida\n");
		}while (mdo < 0 || mdo > 10);
		
		mdor= 1;
		while(mdor <= 10){
			producto = mdo * mdor;
			System.out.printf("%3d * %3d = %3d, mdo, mdor, producto");
			mdor++;
		}
	}
		
}
