package sequencialPOO;
import java.util.Scanner;

public class Atividade16 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Qual a area (em metros quadrados) para ser pintada: ");
		double area = input.nextDouble();
		
		double litros = area/3;
		
		int latas = (int) Math.ceil(litros / 18);
		double valor1 = latas*80;
		
		int galoes = (int) Math.ceil(litros / 3.6);
		double valor2 = galoes*25;

		System.out.println("Se você escolher pintar com latas, precisara de " + latas + " latas e pagara " + valor1 + " reais");
		System.out.println("Se você escolher pintar com galões, precisara de " + galoes + " galões e pagara " + valor2 + " reais");
		
		input.close();
	}

}
