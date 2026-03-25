import java.util.ArrayList;


public class Pilha <T> {
    ArrayList<T> pilha = new ArrayList<>();

    public boolean EstaVazio(){
        
    }

    public void empurrar(T elementos){
        this.pilha.add(elementos);
    }

    public T getEspiar(){
        if(this.isEmpty()){
            return null;
        }
    }
}
