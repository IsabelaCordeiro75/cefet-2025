public class Carro {
    public String modelo;
    private Integer ano;
    private Integer velocidade;

    public Carro(String modelo, Integer ano){
        this.modelo = modelo;
        this.ano = ano;
        this.velocidade = 0;
    }

    public void acelerar(int incre){
        velocidade += incre;
        System.out.println(modelo +" acelera: "+ velocidade +"Km/h");
    }

    public void frear(int decre){
        velocidade-=decre;
        
        if (velocidade < 0) {
            
            velocidade = 0;
            System.out.println(modelo +" freou, velocidade nesse momento: "+ velocidade +"Km/h (O carro está parado)");

        }else{
            System.out.println(modelo +" freou, velocidade nesse momento: "+ velocidade +"Km/h");
        }
        
    }

    public void exibirInformacoes(){
        System.out.println("Modelo: "+ modelo +"\nAno: "+ ano +"\nVelocidade: "+ velocidade +"Km/h");
    }

}
