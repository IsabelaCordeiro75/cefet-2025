package repositorios;

import modelos.Refeicao;
import java.util.List;

public interface RepositorioRefeicao {
    void create(Refeicao refeicao); // Create
    Refeicao retrieve(String idCartaoEstudante); // Read / Retrieve (retorna a primeira encontrada)
    List<Refeicao> retrieveAll(); // Read / Retrieve all
    void update(Refeicao oldRefeicao, Refeicao newRefeicao); // Update substituindo a refeição especificada
    void delete(String idCartaoEstudante); // Delete (remove todas as refeições com este id)
}
