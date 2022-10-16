
public class ejercicio_for {
	public static void main (String [] args) {
		Scanner sc= new Scanner (System.in);
		
		int mdo;
		int contador;
		int producto;
		
		do {
			System.out.println("");
		mdo= 1;
		while(mdo <= 10) {
			mdor= 1;
			while (mdor <= 10) {
				producto = mdo * mdor;
				System.out.printf("%3d, 3d =  %3d/n", mdo, mdor, producto);
			}
			System.out.println();
		}
	}

}
