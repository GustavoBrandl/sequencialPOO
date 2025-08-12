package sequencialPOO;
import java.util.Scanner;

public class Atividade12 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Sua altura: ");
		double h = input.nextDouble();
		
		System.out.print("Qual seu genêro (M ou F): ");
		String genero = input.nextLine();
		
		if(genero == "M") {
			double p = 72.7*h - 58;		
			System.out.print("Peso ideal: " + p);
		}
		else if (genero == "F");{
			double p = 62.1*h - 44.7;		
			System.out.print("Peso ideal: " + p);
		}
		
		input.close();
	}

}
