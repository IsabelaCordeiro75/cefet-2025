public class Conta{
    private String nome;
    private int numero;
    private double saldo;

    public Conta(String nome, int numero, double saldo){
        this.nome = nome;
        this.numero = numero;
        this.saldo = saldo;
    }
    
    public Conta() {
        this.nome = "";
        this.numero = 0;
        this.saldo = 0;
    }

    void depositar(double valor){
        this.saldo = this.saldo + valor;
    }

    boolean sacar(double valor){
        if (this.saldo >= valor){
            this.saldo -= valor;
            return(true);
        } 
        else 
            return false;
    }
    public String getNome(){
        return this.nome;
    }

    public int getNumero(){
        return this.numero;
    }

    public double getSaldo(){
        return this.saldo;
    }
}