import java.util.Scanner;

public class Divisão {
    public static void main(String[] args) throws Exception {
        Scanner scan = new Scanner(System.in);
        
        try {
            System.out.println("Olá! Você irá dividir dois número-----");
            
            System.out.printf("\n->Primerio número: ");
            int n1 = scan.nextInt();

            System.out.printf("->Segundo número: ");
            int n2 = scan.nextInt();

            int resultado = n1/n2;
            System.out.println("\nResultado: "+resultado);

        } catch (ArithmeticException err) {
            System.out.println("Ops! Não é possívivel fazer divisão por zero.");

        } finally {
            System.out.println("\nObrigado por usar o programa!");
            scan.close();
        }
        
    }
}
