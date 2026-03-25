package repositorio.interfaces;

import java.util.List;
import modelos.Composicao;

public interface CompositionRepo {
  void create(Composicao composicao);

  Composicao retrieve(int musicaId, int artistaId);

  List<Composicao> retrieveByArtist(int artistaId);

  List<Composicao> retrieveByMusic(int musicaId);

  List<Composicao> retrieveAll();

  void update(Composicao composicaoAtual, Composicao composicaoAtualizada);

  void delete(int artistaId, int musicaId);
}