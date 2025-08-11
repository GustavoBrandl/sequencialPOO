package sequencialPOO;
import java.util.Scanner;

public class Atividade2 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Informe um numero: ");
		int numero = input.nextInt();
		
		System.out.println("O valor informado foi: "+numero);
		
		input.close();
	}

}
