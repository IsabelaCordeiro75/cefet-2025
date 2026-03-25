package repositories;

import models.Pluviometro;

import java.util.List;
import java.util.ArrayList;

public class RepositorioPluviometroMemoria implements RepositorioPluviometro {
    private final List<Pluviometro> db = new ArrayList<>();

    @Override
    public void createPluviometro(Pluviometro pluviometro){
        this.db.add(pluviometro);
    }

    @Override
    public Pluviometro retrievePluviometro(int id) {
        for (Pluviometro p : db) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public List<Pluviometro> retrievePluviometros() {
        return db;
    }

    @Override
    public void updatePluviometro(Pluviometro pluviometroOld, Pluviometro pluviometroNew) {
        if(pluviometroNew == null) {
            System.err.println("Pluviometro novo invalido.");
            return;
        } else {
            for(int i = 0; i < db.size(); i++) {
            if (db.get(i).getId() == pluviometroOld.getId()) {
                db.set(i, pluviometroNew);
                return;
            }
        }
        }
    }

    @Override
    public void deletePluviometro(Pluviometro pluviometro) {
        if(pluviometro == null) {
            System.err.println("Pluviometro invalido.");
            return;
        } else {
            for(int i = 0; i < db.size(); i++) {
            if (db.get(i).getId() == pluviometro.getId()) {
                db.remove(i);
                return;
            }
        }
        System.err.println("Pluviometro nao encontrado.");
        }
    }
}

