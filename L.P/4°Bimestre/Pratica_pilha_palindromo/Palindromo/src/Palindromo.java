import java.util.Scanner;

public class Palindromo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("--> Digite uma palavra ou texto: ");
        String texto = scanner.nextLine();

        String limpo = texto.toLowerCase().replaceAll(" ", "");

        Pilha<Character> pilha = new Pilha<>();

        for (int i = 0; i < limpo.length(); i++) {
            pilha.adicionar(limpo.charAt(i));
        }

        String invertido = "";
        while (!pilha.vazia()) {
            invertido += pilha.remover();
        }

        boolean ehumPalidromo = limpo.equals(invertido);

        System.out.println("\nTexto original: " + texto);
        System.out.println("Texto limpo:    " + limpo);
        System.out.println("Texto invertido: " + invertido);
        System.out.println("\n--> Resultado: " + (ehumPalidromo ? "É UM palíndromo!" : "NÃO é um palíndromo."));

        scanner.close();
    }
}
