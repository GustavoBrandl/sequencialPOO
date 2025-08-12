package sequencialPOO;
import java.util.Scanner;

public class Atividade9 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Qual a temperatura em farenheit: ");
		double farenheit = input.nextDouble();
		
		double celsius = 5*(farenheit-32)/9;
		
		System.out.println("Temperatura em celsius: " + celsius);
		
		input.close();
	}

}
