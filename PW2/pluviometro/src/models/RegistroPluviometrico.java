package models;

import java.time.LocalDate;

public class RegistroPluviometrico {
    private LocalDate data;
    private double volumeChuva;
    private Pluviometro pluviometro;

    public RegistroPluviometrico(int id, LocalDate data, double volumeChuva, Pluviometro pluviometro) {
        this.data = data;
        this.volumeChuva = volumeChuva;
        this.pluviometro = pluviometro;
    }

    public RegistroPluviometrico() {
        this.data = LocalDate.now();
        this.volumeChuva = 0.0;
        this.pluviometro = new Pluviometro("Desconhecido", 0);
    }

    public void setData(LocalDate data) {
        this.data = data;
    } 

    public LocalDate getData() {
        return data;
    }

    public void setVolumeChuva(float volumeChuva) {
        this.volumeChuva = volumeChuva;
    }

    public double getVolumeChuva() {
        return volumeChuva;
    }

    public void setPluviometro(Pluviometro pluviometro) {
        this.pluviometro = pluviometro;
    }

    public Pluviometro getPluviometro() {
        return pluviometro;
    }
}
