public abstract class Conta{
    private Cliente cliente;
    private int numero;
    private double saldo;
    
    public Conta(Cliente cliente, int numero, double saldo){
        this.cliente = cliente;
        this.numero = numero;
        this.saldo = saldo;
    }
    
    public Cliente getCliente() {
        return cliente;
    }
    
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getNumero(){
        return numero;
    }

    public void setNumero(int numero){
        this.numero = numero;
    }

    public double getSaldo(){
        return saldo;
    }

    public void setSaldo(double saldo){
        this.saldo = saldo;
    }

    public void depositar(double valor){
        this.saldo += valor;
    }

    public abstract void sacar(double valor);

    public double consultarSaldo(){
        return this.saldo;
    }
        
}