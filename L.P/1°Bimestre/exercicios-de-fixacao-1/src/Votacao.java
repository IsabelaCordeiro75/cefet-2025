import java.util.Scanner;

public class Votacao {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Digite sua idade: ");
        int idade = scan.nextInt();

        scan.close();

        if (idade < 16)
            System.out.println("Você não pode votar.");
        else if (idade < 18 || idade > 65)
            System.out.println("Seu voto é facultativo.");
        else
            System.out.println("Seu voto é obrigatório.");
    }
}
