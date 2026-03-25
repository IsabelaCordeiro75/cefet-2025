import java.util.ArrayList;
import java.util.List;

interface Observador {
    void atualizar(String mensagem);
}

class Leitores {
    private String nome;
    public Leitores(String nome){
        this.nome=nome;
    }
    public void atualizar(String mensagem){
        System.out.println(nome+" recebeu a mensagem: "+mensagem);
    }

}

class Bookcon {
    private List<Observador> leitores = new ArrayList<>();
    public void adicionar(Observador observador) {leitores.add(observador);}
    public void lançarLivro(String nomeLivro){
        for(Observador l:leitores){
            l.atualizar("Novo livro:"+ nomeLivro);
        }
    }
}
