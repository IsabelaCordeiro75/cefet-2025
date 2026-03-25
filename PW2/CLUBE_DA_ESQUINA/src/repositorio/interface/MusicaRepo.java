package repositorio.interfaces;

import java.util.List;
import modelos.Musica;

public interface MusicaRepo {
  void create(Musica musica);

  Musica retrieve(int id);

  List<Musica> retrieveAll();

  void update(Musica musicaAtual, Musica musicaAtualizada);

  void delete(int id);
}