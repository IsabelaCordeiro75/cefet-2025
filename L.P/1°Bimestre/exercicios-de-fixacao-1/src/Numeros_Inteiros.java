import java.util.Scanner;

public class Numeros_Inteiros {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int cont = 0;
        int soma = 0;

        while (true) 
        {
            System.out.print("Digite um número inteiro (negativo para sair): ");
            int num = scanner.nextInt();

            if (num < 0) 
            {
                break;
            }

            soma += num;
            cont++;
        }

        if (cont == 0) 
        {
            System.out.println("\nNenhum número válido!");
        } 
        else 
        {
            double media = (double) soma / cont;
            System.out.println("\nQuantidade de números digitados: " + cont);
            System.out.println("Média dos números: " + media);
        }

        scanner.close();
    }
}
