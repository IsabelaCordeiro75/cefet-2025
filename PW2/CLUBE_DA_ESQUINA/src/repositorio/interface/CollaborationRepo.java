package repositorio.interfaces;

import java.time.LocalDate;
import java.util.List;
import modelos.Colaboracao;

public interface CollaborationRepo {
  void create(Colaboracao colaboracao);

  Colaboracao retrieve(int artistaId, int musicaId);

  List<Colaboracao> retrieveAll();

  void update(Colaboracao colaboracaoAtual, Colaboracao colaboracaoAtualizada);

  void delete(int id, LocalDate data);
}