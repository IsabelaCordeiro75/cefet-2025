import java.util.ArrayList;
import java.util.Scanner;


class Conta {
    private float saldo;
    private String nome;
    private int numero;

    /*Dentro do construtor a gnt inicializa os valores  dos atributos*/
    public Conta(float saldo,  String nome,  int numero){
        this.saldo = saldo;
        this.nome = nome;
        this.numero = numero;
    }

    /*Depositar na conta*/
    void depositar(float valor) {
        this.saldo += valor;
    }

    /*Sacar na conta*/
    boolean sacar(float valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            return true;
        } 
        else {
            System.out.println("O saque não foi efetuado!");
            return false;
        }
    } 

    public String getNome(){
        return this.nome;
    }
    public float getSaldo(){
        return this.saldo;
    }
    public int getNumero(){
        return this.numero;
    }
}


public class Questao_1 {
        public static void main(String[] args) {

        ArrayList<Conta> listaContas = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        int opc;        

        do {

            float valor;

                /*Menu das opições do que fazer na conta */
                System.out.print("<== MENU ==>\n");
                System.out.print("1 - Criar uma nova conta.\n");
                System.out.print("2 - Consultar o saldo de uma conta ja existente.\n");
                System.out.print("3 - Sacar.\n");
                System.out.print("4 - Depositar.\n");
                System.out.print("Outro número para terminar a execução.\n");
                System.out.print("Escolha uma opcao:");
                
                opc = scanner.nextInt();
                scanner.nextLine();

                /*Para criar uma nova conta */
                if(opc == 1){
                    System.out.println("Você vai criar uma nova conta!");
                    
                    System.out.print("--> Titular: ");
                    String nome = scanner.nextLine();

                    System.out.print("--> Saldo inicial: R$ ");
                    float saldoInicial = scanner.nextFloat();
                    scanner.nextLine();

                    int numeroConta = listaContas.size() + 1;

                    Conta novaConta = new Conta(saldoInicial, nome, numeroConta);
                    listaContas.add(novaConta);

                    System.out.println("Conta criada com sucesso! Número: " + novaConta.getNumero());
                    System.out.println("\n ");
                }

                else if (opc >= 2 && opc <= 4) {
                    System.out.print("Informe o número da conta: ");
                    int numConta = scanner.nextInt(); 

                /*Busca pela conta com o número informado */ 
                    Conta c = null;
                    for (Conta conta : listaContas) { /*Enquanto tiver um elemento do tipo conta ele vai verificar */
                        if (conta.getNumero() == numConta) {
                            c = conta;
                            break;
                        }
                    }

                /*Se conta não for encontrada, volta ao menu */ 
                if (c == null) {
                    System.out.println("Conta não encontrada!\n\n");
                    continue;
                }

                if (opc == 2) {
                    System.out.printf("Saldo atual (Conta %d): R$ %.2f", c.getNumero(), c.getSaldo());
                    System.out.println("\n ");
                }
                /*Sacar valor*/
                else if (opc == 3) {
                    System.out.print("Valor a sacar: R$ ");
                    valor = scanner.nextFloat();
                    if (c.sacar(valor)) {
                        System.out.println("Saque realizado com sucesso!\n\n");
                    } else {
                        System.out.println("Saldo insuficiente.\n");
                    }
                }

                else if(opc == 4){
                    System.out.print("Valor a ser depositado: R$ ");
                    valor = scanner.nextFloat();
                    c.depositar(valor);

                    System.out.printf("Deposito realizado com sucesso!\n\n");
                }
                
            }else {
                    System.out.println("Programa encerrado.."); 
                    scanner.nextLine();
                    break;
            }
        }while (opc == 1 || opc == 2 || opc == 3 || opc == 4);
    }
}