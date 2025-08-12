package sequencialPOO;
import java.util.Scanner;

public class Atividade11 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Sua altura: ");
		double altura = input.nextDouble();
		
		double peso = 72.7*altura - 58;
		
		System.out.print("Peso ideal: " + peso);
		
		input.close();
	}

}
