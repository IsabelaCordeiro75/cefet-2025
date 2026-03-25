import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n=========== MENU ===========");
            System.out.println("1. Inverter Texto");
            System.out.println("2. Validar Parenteses/Chaves/Colchetes");
            System.out.println("3. Sair");
            System.out.print("--> Escolha: ");
            opc = scanner.nextInt();

            switch (opc) {
                case 1:
                    inverterTexto(scanner);
                    break;
                case 2:
                    validarParenteses(scanner);
                    break;
                case 3:
                    System.out.println("Encerrando...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opc != 3);

        scanner.close();
    }

    static void inverterTexto(Scanner scanner) {
        scanner.nextLine();
        System.out.print("--> Digite o texto: ");
        String texto = scanner.nextLine();

        Pilha<Character> pilha = new Pilha<>();

        for (int i = 0; i < texto.length(); i++) {
            pilha.adicionar(texto.charAt(i));
        }

        String invertido = "";
        while (!pilha.vazia()) {
            invertido += pilha.remover();
        }

        System.out.println("Original:  " + texto);
        System.out.println("Invertido: " + invertido);
    }

    static void validarParenteses(Scanner scanner) {
        scanner.nextLine();
        System.out.print("--> Digite a expressao: ");
        String expr = scanner.nextLine();

        Pilha<Character> pilha = new Pilha<>();
        boolean valida = true;

        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);

            if (c == '(' || c == '[' || c == '{') {
                pilha.adicionar(c);
            } else if (c == ')' || c == ']' || c == '}') {
                if (pilha.vazia()) {
                    valida = false;
                    break;
                }
                char topo = pilha.remover();
                if ((c == ')' && topo != '(') ||
                        (c == ']' && topo != '[') ||
                        (c == '}' && topo != '{')) {
                    valida = false;
                    break;
                }
            }
        }

        if (!pilha.vazia()) {
            valida = false;
        }

        System.out.println("Resultado: " + (valida ? "VALIDA" : "INVALIDA"));
    }
}
