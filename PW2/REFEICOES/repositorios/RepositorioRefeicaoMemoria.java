package repositorios;

import modelos.Refeicao;
import java.util.ArrayList;
import java.util.List;

public class RepositorioRefeicaoMemoria implements RepositorioRefeicao {
    private ArrayList<Refeicao> refeicoes;

    public RepositorioRefeicaoMemoria() {
        this.refeicoes = new ArrayList<>();
    }

    @Override
    public void create(Refeicao refeicao) {
        if (this.refeicoes.contains(refeicao)) {
            throw new IllegalArgumentException("Refeição já registrada para este estudante na data especificada.");
        }
        this.refeicoes.add(refeicao);
    }

    @Override
    public Refeicao retrieve(String idCartaoEstudante) {
        for (Refeicao r : this.refeicoes) {
            if (r.getIdCartaoEstudante().equals(idCartaoEstudante)) {
                return r;
            }
        }
        return null;
    }

    @Override
    public List<Refeicao> retrieveAll() {
        return this.refeicoes;
    }

    @Override
    public void update(Refeicao oldRefeicao, Refeicao newRefeicao) {
        for (int i = 0; i < this.refeicoes.size(); i++) {
            if (this.refeicoes.get(i).equals(oldRefeicao)) {
                // if newRefeicao equals some other existing entry (different index), prevent duplicate
                if (!oldRefeicao.equals(newRefeicao) && this.refeicoes.contains(newRefeicao)) {
                    throw new IllegalArgumentException("Já existe uma refeição registrada para este estudante na nova data.");
                }
                this.refeicoes.set(i, newRefeicao);
                return;
            }
        }
        throw new IllegalArgumentException("Refeição a ser atualizada não encontrada.");
    }

    @Override
    public void delete(String idCartaoEstudante) {
        this.refeicoes.removeIf(r -> r.getIdCartaoEstudante().equals(idCartaoEstudante));
    }
}
