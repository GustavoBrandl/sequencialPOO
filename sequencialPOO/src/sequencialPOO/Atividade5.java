package sequencialPOO;
import java.util.Scanner;

public class Atividade5 {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Cm: ");
		int cm = input.nextInt();
		
		float metros = cm/100F;
		
		System.out.print("Metros: " + metros);
		
		input.close();
	}

}
