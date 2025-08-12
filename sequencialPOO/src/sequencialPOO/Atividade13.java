package sequencialPOO;
import java.util.Scanner;

public class Atividade13 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Qual o total de peso dos peixes: ");
		double peso = input.nextDouble();
		
		double excedido;
		double valor;
		
		if(peso>50) {
			excedido = peso-50;
			System.out.print("Peso excedido: " + excedido);
			
			valor = excedido * 4;
			System.out.print("Valor a pagar: " + valor);
		} else {
			System.out.print("Peso não excede");
			excedido = 0;
			valor = 0;
		}
		
		input.close();
	}

}
