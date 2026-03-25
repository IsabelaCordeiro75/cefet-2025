/*
INTEGRANTES:
Eduarda Vasconcelos
Isabela Cordeiro
*/

public class APP {
    public static void main(String[] args) throws Exception {
        ContaPoupanca c = new ContaPoupanca("CorVas", 1, 1000);
        
        System.out.println("\n");
        System.out.println("CONTA POUPANÇA\n");
        
        System.out.println("Saldo inicial : R$" + c.getSaldo());
        System.out.println("Depósito de R$500.0");
        c.depositar(500);
        System.out.println("Saldo atual: R$" + c.getSaldo());
        System.out.println("Saque de R$200.0");
        c.sacar(200);
        System.out.println("Saldo atual: R$" + c.getSaldo());
        System.out.println("Reajuste de 5%");
        c.reajuste(5.0);
        System.out.println("Saldo final: R$" + c.getSaldo());
        
    }
}