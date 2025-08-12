package sequencialPOO;
import java.util.Scanner;

public class Atividade8 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Quanto você ganha por hora: ");
		double dinheiro = input.nextDouble();
		
		System.out.print("Quantas horas você trabalhou no ultimo mês: ");
		int horas = input.nextInt();
		
		double total = dinheiro*horas;
		
		System.out.println("Você ganhou, no ultimo mês: " + total);

		input.close();
	}

}
