package sequencialPOO;
import java.util.Scanner;

public class Atividade7 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Lateral do quadrado: ");
		double lado = input.nextDouble();
		
		double area = lado*lado;
		
		System.out.println("Area total do quadrado: " + area);
		
		input.close();
	}

}
