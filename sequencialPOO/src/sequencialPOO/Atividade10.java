package sequencialPOO;
import java.util.Scanner;

public class Atividade10 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Me diga um numero inteiro: ");
		int numero1 = input.nextInt();
		
		System.out.print("Me diga um numero inteiro: ");
		int numero2 = input.nextInt();
		
		System.out.print("Me diga um numero real: ");
		float numero3 = input.nextFloat();
				
		float a = (numero1 * 2)*(numero2 / 2);
		
		float b = (numero1 *3) + numero3;
		
		float c = numero3*numero3*numero3;
		
		System.out.println("O produto do dobro do primeiro com metade do segundo: " + a);
		System.out.println("A soma do triplo do primeiro com o terceiro: " + b);
		System.out.println("O terceiro elevado ao cubo: " + c);
		
		input.close();
	}

}
