package sequencialPOO;
import java.util.Scanner;

public class Atividade3 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Informe um numero: ");
		int numeroA = input.nextInt();
		
		System.out.print("Informe um outro numero: ");
		int numeroB = input.nextInt();
		
		int soma = numeroA + numeroB;
		
		System.out.println("A soma dos numeros informados foi: " + soma);
		
		input.close();
	}

}
