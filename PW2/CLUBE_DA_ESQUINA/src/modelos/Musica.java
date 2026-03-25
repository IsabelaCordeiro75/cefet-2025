package modelos;

import java.time.LocalDate;
import java.util.Objects;

public class Musica {
  private static int idCont = 0;
  private int id;
  private String nome;
  private int duracao;
  private LocalDate dataRealizacao;

  public Musica(String nome, int duracao, LocalDate dataRealizacao) {
    this.id = ++idCont;
    this.nome = nome;
    this.duracao = duracao;
    this.dataRealizacao = dataRealizacao;
  }

  public Musica(int id, String nome, int duracao, LocalDate dataRealizacao) {
    this.id = id;
    this.nome = nome;
    this.duracao = duracao;
    this.dataRealizacao = dataRealizacao;
  }

  public int getId() {
    return this.id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public String getNome() {
    return this.nome;
  }

  public void setNome(String nome) {
    this.nome = nome;
  }

  public int getDuracao() {
    return this.duracao;
  }

  public void setDuracao(int duracao) {
    this.duracao = duracao;
  }

  public LocalDate getDataRealizacao() {
    return this.dataRealizacao;
  }

  public void setDataRealizacao(LocalDate dataRealizacao) {
    this.dataRealizacao = dataRealizacao;
  }

  @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;

    if (obj == null || this.getClass() != obj.getClass())
      return false;

    Musica musica = (Musica) obj;

    return Objects.equals(this.getId(), musica.getId());
  }
}