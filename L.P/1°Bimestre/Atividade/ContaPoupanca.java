public class ContaPoupanca extends Conta{

    public ContaPoupanca(String nome, int numero, double saldo){
        super(nome, numero, saldo);
    }
    
    void reajuste(double por){
        double saldo = this.getSaldo();
        por = por/100;
        depositar((saldo*por));
    }
}