package sequencialPOO;
import java.util.Scanner;

public class Atividade6 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Raio do circulo: ");
		double raio = input.nextDouble();
		
		double area = (raio*raio)*Math.PI;
		
		System.out.println("Area total: " + area);
		
		input.close();
	}

}
