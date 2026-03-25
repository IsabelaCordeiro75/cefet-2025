public class Aviao implements Comparable<Aviao> {
    
    private String nome;
    private int prioridade;

    // Construtor
    public Aviao(String nome, int prioridade) {
        this.nome = nome;
        this.prioridade = prioridade;
    }

    @Override
    public int compareTo(Aviao outro) {

        if(this.prioridade > outro.prioridade) {
            return -1; // Eu venho ANTES de você 
        } else if(this.prioridade < outro.prioridade) {
            return 1; // Eu venho DEPOIS de você
        } else { 
            return 0; // Somos IGUAIS
        }
    }

    public String getNome() {
        return nome;
    }

    public int getPrioridade() {
        return prioridade;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }
}
