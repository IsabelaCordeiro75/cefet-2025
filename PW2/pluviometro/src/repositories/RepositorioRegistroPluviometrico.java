package repositories;

import models.*;

import java.util.List;

public interface RepositorioRegistroPluviometrico {
    public void createRegistroPluviometrico(RegistroPluviometrico registro);
    public List<RegistroPluviometrico> retrieveRegistroPluviometricos();
    public void updateRegistroPluviometrico(RegistroPluviometrico regOld, RegistroPluviometrico regNew);
    public void deleteRegistroPluviometrico(RegistroPluviometrico registro);
}
    