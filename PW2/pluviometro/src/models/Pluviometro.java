package models;

import models.Pluviometro;

public class Pluviometro {
    private int id;
    private String localizacao;
    private double max = 100.0;

    public Pluviometro(String localizacao, int id) {
        this.localizacao = localizacao;
        this.id = id;
    }

    public Pluviometro () {
        this.localizacao = "Desconhecido";
        this.id = 0;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public double getMax() {
        return max;
    }
}
