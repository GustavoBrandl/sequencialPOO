package sequencialPOO;
import java.util.Scanner;

public class Atividade15 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Qual a area (em metros quadrados) para ser pintada: ");
		double area = input.nextDouble();
		
		double litros = area/3;
		int latas = (int) Math.ceil(litros / 18);
		double valor = latas*80;
		
		System.out.println("O total de latas a ser comprado é: " + latas);
		System.out.println("O preço a ser pago é: " + valor);
		
		input.close();
	}

}
