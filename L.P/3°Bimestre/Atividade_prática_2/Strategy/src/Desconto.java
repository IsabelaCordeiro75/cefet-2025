interface Desconto {
    void desconto(double valor);
}

class Estudante implements Desconto {
    public void desconto(double valor){
        System.out.println("O desconto de estudante é: "+valor);
    }
}

class Idoso implements Desconto{
    public void desconto(double valor){
        System.out.println("O desconto de idoso é: "+ valor);
    }
}

class Descontar{
    private Desconto estrategia;
    public Descontar(Desconto estrategia){
        this.estrategia = estrategia;
    }
    public void fecharDesconto(double valor){
        estrategia.desconto(valor);
    }
}