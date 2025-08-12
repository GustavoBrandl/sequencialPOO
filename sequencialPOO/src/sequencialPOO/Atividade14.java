package sequencialPOO;
import java.util.Scanner;

public class Atividade14 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.print("Quanto você ganha por hora: ");
		double dinheiro = input.nextDouble();
		
		System.out.print("Quantas horas você trabalhou no ultimo mês: ");
		int horas = input.nextInt();
		
		double bruto = dinheiro*horas;
		
		double ir = bruto * 0.11;
		double inss = bruto * 0.08;
		double sindicato = bruto * 0.05;
		
		double liquido = bruto-ir-inss-sindicato;
		
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("Salario bruto: " + bruto);
		System.out.println("Imposto de renda: " + ir);
		System.out.println("Inss: " + inss);
		System.out.println("Sindicato: " + sindicato);
		System.out.println("Salario liquido: " + liquido);
		
		input.close();
	}

}
