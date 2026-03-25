package modelos;

import java.time.LocalDate;
import java.util.Objects;

public class Colaboracao {
  private int artistaId;
  private LocalDate data;
  private int nivel;

  public Colaboracao(int artistaId, LocalDate data, int nivel)

  {
    this.artistaId = artistaId;
    this.data = data;
    this.nivel = nivel;
  }

  public int getArtistaId() {
    return this.artistaId;
  }

  public void setArtistaId(int artistaId) {
    this.artistaId = artistaId;
  }

  public LocalDate getData() {
    return this.data;
  }

  public void setData(LocalDate data) {
    this.data = data;
  }

  public int getNivel() {
    return this.nivel;
  }

  public void setNivel(int nivel) {
    this.nivel = nivel;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;

    if (obj == null || this.getClass() != obj.getClass())
      return false;

    Colaboracao colaboracao = (Colaboracao) obj;

    return Objects.equals(this.getArtistaId(), colaboracao.getArtistaId()) &&
        Objects.equals(this.getData(), colaboracao.getData());
  }
}