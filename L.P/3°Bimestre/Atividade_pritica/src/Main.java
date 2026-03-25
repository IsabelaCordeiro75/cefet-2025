public class Main {
    public static void main(String[] args) throws Exception {
        Carro carro1 = new Carro("Ferrari", 1998);
        Carro carro2 = new Carro("Fusca", 1993);

        System.out.println("---------------  "+ carro1.modelo +"  ---------------\n");

        carro1.exibirInformacoes();
        carro1.acelerar(20);
        carro1.frear(10);

        System.out.println("\n\n---------------  "+ carro2.modelo +"  ---------------\n");
        carro2.exibirInformacoes();
        carro2.acelerar(30);
        carro2.frear(30);

    }
}
