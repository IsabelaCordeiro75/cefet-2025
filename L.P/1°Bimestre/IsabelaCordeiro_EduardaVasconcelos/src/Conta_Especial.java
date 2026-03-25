public class Conta_Especial extends Conta {
   private double limite;

   public Conta_Especial(Cliente cliente, int numero, double saldo, double limite) {
      super(cliente, numero, saldo);
      this.limite = limite;
   }

   public double getLimite(){
      return limite;
   }

   public void setLimite(double limite){
      this.limite = limite;
   }

   @Override
   public void sacar(double valor) {
      if(getSaldo() + limite >= valor){
         setSaldo(getSaldo() - valor);
      } else{
         System.out.println("\u001B[31mLimite excedido. Saque não autorizado.\u001B[0m");
      }
   }
}
