package repositorio.interfaces;

import java.util.List;
import modelos.Artista;

public interface ArtistaRepo {
  void create(Artista artista);

  Artista retrieve(int id);

  List<Artista> retrieveAll();

  void update(Artista artistaAtual, Artista artistaAtualizado);

  void delete(int id);
}