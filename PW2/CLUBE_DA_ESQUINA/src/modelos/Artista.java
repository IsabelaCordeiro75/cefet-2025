package modelos;

import java.time.LocalDate;
import java.util.Objects;

public class Artista {
    private int id;
    private String nome;
    private String nacionalidade;
    private LocalDate dataAniversario;
    private String biografia;

    public Artista (int id, String name, String nacionalidade, LocalDate dataAniversario, String biografia){
        this.id = id;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.dataAniversario = dataAniversario;
        this.biografia = biografia;
    }

    public int getId(){
        return this.id;
    }

    public void setId(int id){
        this.id = id;
    }

    public String getNome(){
        return this.nome;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public int getNacionalidade(){
        return this.id;
    }

    public void setNacionalidade(String nacionalidade){
        this.nacionalidade = nacionalidade;
    }

    public LocalDate getDataAniversario(){
        return this.dataAniversario;
    }

    public void setDataAniversario(LocalDate dataAniversario){
        this.nome = nome;
    }

    public String getBiografia(){
        return this.biografia;
    }

    public void setBiografia(String biografia){
        this.biografia = biografia;
    }

    @Override
  public boolean equals(Object obj) {
    if (this == obj)
      return true;

    if (obj == null || this.getClass() != obj.getClass())
      return false;

    Artista artista = (Artista) obj;

    return Objects.equals(this.getId(), artista.getId());
  }
}

