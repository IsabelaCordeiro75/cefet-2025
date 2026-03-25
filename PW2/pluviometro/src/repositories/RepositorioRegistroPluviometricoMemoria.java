package repositories;

import models.RegistroPluviometrico;

import java.util.List;
import java.util.ArrayList;

public class RepositorioRegistroPluviometricoMemoria implements RepositorioRegistroPluviometrico {
    private ArrayList<RegistroPluviometrico> registros = new ArrayList<>();

    public void createRegistroPluviometrico(RegistroPluviometrico registro) {
        if (registro.getPluviometro().getMax() < registro.getVolumeChuva()) {
            System.err.println("Volume de chuva excede a capacidade do pluviometro.");
            return;
        }

        if (registro.getVolumeChuva() < 0) {
            System.err.println("Volume de chuva nao pode ser negativo.");
            return;
        }

        for (RegistroPluviometrico r : this.registros){
            if (r.getData().equals(registro.getData()) && r.getPluviometro().equals(registro.getPluviometro())) {
                System.err.println("Ja existe um registro para este pluviometro nesta data.");
                return;
            }
        }

        this.registros.add(registro);
    }

    public List<RegistroPluviometrico> retrieveRegistroPluviometricos() {
        return registros;
    }

    public void updateRegistroPluviometrico(RegistroPluviometrico regOld, RegistroPluviometrico regNew) {
        for (int i = 0; i < this.registros.size(); i++) {
            if (this.registros.get(i).equals(regOld)) {
                this.registros.set(i, regNew);
                return;
            }
        }
    }

    public void deleteRegistroPluviometrico(RegistroPluviometrico registro) {
       if(registro == null) {
            System.err.println("Registro invalido.");
            return;
        } else {
            for(int i = 0; i < this.registros.size(); i++) {
            if (this.registros.get(i).equals(registro)) {
                this.registros.remove(i);
                return;
            }
        }
        System.err.println("Pluviometro nao encontrado.");
        } 
    }
}
