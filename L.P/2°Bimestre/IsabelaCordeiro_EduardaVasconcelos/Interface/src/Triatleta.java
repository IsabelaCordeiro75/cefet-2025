public class Triatleta extends Pessoa 
                implements Nadador, Corredor, Ciclista{

    public Triatleta (String nome){
        super(nome);
    }

    @Override
    public void aquecer(){
        System.out.println("Triatleta aquecendo!");
    }

    @Override
    public void nadar(){
        System.out.println("Triatleta nadando");
    }

    @Override
    public void correr() {
        System.out.println("Triatleta correndo");
    }

    @Override
    public void correrDeBicicleta() {
        System.out.println("Triatleta pedalando");
    }
}
