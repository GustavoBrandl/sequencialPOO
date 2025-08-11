package sequencialPOO;
import java.util.Scanner;

public class Atividade4 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Informe um numero: ");
		float notaA = input.nextFloat();
		
		System.out.print("Informe um numero: ");
		float notaB = input.nextFloat();
		
		System.out.print("Informe um numero: ");
		float notaC = input.nextFloat();
		
		System.out.print("Informe um numero: ");
		float notaD = input.nextFloat();
		
		float media = (notaA + notaB + notaC + notaD)/4F;

		System.out.print("Media das notas: " + media);
		input.close();
	}

}
