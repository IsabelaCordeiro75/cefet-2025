
import java.util.Scanner;


public class Main
{
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.print("Olá! Digite um número inteiro: ");
		String num = scan.nextLine();

		try {
			int numero = Integer.parseInt(num);
			System.out.println("Número digitado: "+numero);
		} catch (NumberFormatException e) {
			System.out.println("Eita! O número que você digitou não é inteiro!");
		} finally{
			System.out.println("\nAgora o programa irá se encerrar...");
		}
	}
}
