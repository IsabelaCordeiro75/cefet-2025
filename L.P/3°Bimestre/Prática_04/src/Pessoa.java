
public class Pessoa {
    private String nome;
    private int idade;

    public void apresentar() {
        System.out.println("Meu nome é "+ nome +" e tenho "+ idade + " anos");
    }

    public void SetNome(String nome){
        this.nome = nome;
    }
    
    public void SetIdade(int idade){
        this.idade = idade;
    }

}

