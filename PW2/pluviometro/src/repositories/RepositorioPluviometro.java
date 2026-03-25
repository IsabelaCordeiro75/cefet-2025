package repositories;

import java.util.List;

import models.Pluviometro;
    
public interface RepositorioPluviometro {
    public void createPluviometro(Pluviometro pluviometro);
    public Pluviometro retrievePluviometro(int id);
    public List<Pluviometro> retrievePluviometros();
    public void updatePluviometro(Pluviometro pluviometroOld, Pluviometro pluviometroNew);
    public void deletePluviometro(Pluviometro pluviometro);
}
