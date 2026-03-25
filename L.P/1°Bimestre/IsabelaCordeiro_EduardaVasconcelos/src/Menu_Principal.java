import java.util.ArrayList;
import java.util.Scanner;

public class Menu_Principal {
    public static void main(String[] args) {
        ArrayList<Conta> listaContas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opc;         

        do {

            double valor;
            
                /*Menu das opições do que fazer na conta */
                System.out.print("\u001B[35m<== MENU ==>\u001B[0m\n");
                System.out.print("1 - Criar Conta Poupança.\n");
                System.out.print("2 - Criar Conta Especial.\n");
                System.out.print("3 - Depositar.\n");
                System.out.print("4 - Sacar.\n");
                System.out.print("5 - Consultar saldo\n");
                System.out.println("0 - Sair.");
                System.out.println("--------------");
                System.out.print("\u001B[33mEscolha uma opcao: \u001B[0m");
                
                opc = scanner.nextInt();
                scanner.nextLine();
                System.out.print("\033[H\033[2J");
                System.out.flush();
                
                switch(opc){
                    case 1: {
                        System.out.print("\n\n\u001B[35mVocê vai criar uma Conta Poupança!\u001B[0m\n");
                        scanner.nextLine();
                        System.out.print("--> Nome do cliente: ");
                        String nome = scanner.nextLine();
                        System.out.print("--> CPF do cliente: ");
                        String cpf = scanner.nextLine();
                        Cliente cliente = new Cliente(nome, cpf);

                        System.out.print("--> Número da conta: ");
                        int numero = scanner.nextInt();
                        System.out.print("--> Saldo inicial: ");
                        double saldo = scanner.nextDouble();

                        Conta_Poupanca conta = new Conta_Poupanca(cliente, numero, saldo);
                        conta.reajuste(0.05);
                        listaContas.add(conta);
                        System.out.print("\u001B[32m\nConta Poupança criada com sucesso!\n\n\u001B[0m");
                        break;
                    }

                    case 2: {
                        System.out.print("\n\n\u001B[35mVocê vai criar uma Conta Especial!\u001B[0m\n");
                        String nome = scanner.nextLine();
                        System.out.print("--> CPF do cliente: ");
                        String cpf = scanner.nextLine();
                        Cliente cliente = new Cliente(nome, cpf);

                        System.out.print("--> Número da conta: ");
                        int numero = scanner.nextInt();
                        System.out.print("--> Saldo inicial: ");
                        double saldo = scanner.nextDouble();
                        System.out.print("--> Limite da conta especial: ");
                        double limite = scanner.nextDouble();

                        Conta conta = new Conta_Especial(cliente, numero, saldo, limite);
                        listaContas.add(conta);
                        System.out.println("\u001B[32mConta Especial criada com sucesso!\n\u001B[0m");
                        break;
                    }

                    case 3: {
                        System.out.print("\n\n\u001B[35mVocê irá efetuar um depósito\u001B[0m\n");
                        System.out.print("--> Número da conta: ");
                        int numero = scanner.nextInt();
                        System.out.print("--> Valor para depositar: ");
                        valor = scanner.nextDouble();

                        for (Conta conta : listaContas) {
                            if (conta.getNumero() == numero) {
                                conta.depositar(valor);
                                System.out.println("\u001B[32mDepósito realizado.\u001B[0m");
                            }
                        }
                        break;
                    }

                    case 4: {
                        System.out.print("\n\n\u001B[35mVocê irá efetuar um saque\u001B[0m\n");
                        System.out.print("--> Número da conta: ");
                        int numero = scanner.nextInt();
                        System.out.print("--> Valor para saque: ");
                        valor = scanner.nextDouble();

                        for (Conta conta : listaContas) {
                            if (conta.getNumero() == numero) {
                                conta.sacar(valor);
                            }
                        }
                        break;
                    }

                    case 5: {
                        System.out.print("\n\n\u001B[35mSeu saldo irá ser consultado\u001B[0m\n");
                        System.out.print("--> Número da conta: ");
                        int numero = scanner.nextInt();

                        for (Conta conta : listaContas) {
                            if (conta.getNumero() == numero) {
                                System.out.println("Saldo: R$" + conta.consultarSaldo());
                            }
                        }
                        break;
                    }

                    case 0:
                        System.out.println("\u001B[90mPrograma encerrado..\u001B[0m");
                        break;

                    default:
                        System.out.println("\u001B[31mOpção inválida!\u001B[0m");
                }
        } while (opc != 0);

        scanner.close();
    }       
}