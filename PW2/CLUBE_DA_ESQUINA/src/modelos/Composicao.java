package modelos;

import java.util.Objects;

public class Composicao {
  private int musicaId;
  private int artistaId;

  public Composicao(int musicaId, int artistaId) {
    this.musicaId = musicaId;
    this.artistaId = artistaId;
  }

  public int getMusicaId() {
    return this.musicaId;
  }

  public void setMusicaId(int musicaId) {
    this.musicaId = musicaId;
  }

  public int getArtistaId() {
    return this.artistaId;
  }

  public void setArtistaId(int artistaId) {
    this.artistaId = artistaId;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;

    if (obj == null || this.getClass() != obj.getClass())
      return false;

    Composicao composicao = (Composicao) obj;

    return Objects.equals(this.getMusicaId(), composicao.getMusicaId()) &&
        Objects.equals(this.getArtistaId(), composicao.getArtistaId());
  }
}