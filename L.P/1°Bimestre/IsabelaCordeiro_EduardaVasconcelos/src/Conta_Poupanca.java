public class Conta_Poupanca extends Conta 
      implements Investimento{

   public Conta_Poupanca(Cliente cliente, int numero, double saldo) {
      super(cliente, numero, saldo);
   }

   @Override
   public void sacar(double valor){
      if(getSaldo() >= valor){
         setSaldo(getSaldo() - valor);
      } else{
         System.out.println("\u001B[31mSaldo insuficiente para o saque.\\u001B[0m");
         System.out.flush();
      }
   }

   @Override
   public void reajuste(double per){
      setSaldo(getSaldo() + getSaldo() * per / 100);
   }
}
