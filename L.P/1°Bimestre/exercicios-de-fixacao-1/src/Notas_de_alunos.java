import java.util.Scanner;

public class Notas_de_alunos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.close();
        double[] notas = new double[10];
        double soma = 0;
        
        for (int i = 0; i < 10; i++) 
        {
            System.out.print("Digite a nota do" + (i + 1) + "aluno: ");
            notas[i] = scanner.nextDouble();
            soma += notas[i];
        }

        double media = soma / 10;
        System.out.println("\nMédia das notas: " + media);

        int acima = 0, abaixo = 0;
        for (int i = 0; i < 10; i++) 
        {
            if (notas[i] > media) 
            {
                acima++;
            } 
            else if (notas[i] < media) 
            {
                abaixo++;
            }
        }

        System.out.println("Quantidade de notas acima da média: " + acima);
        System.out.println("Quantidade de notas abaixo da média: " + abaixo);

    }
}