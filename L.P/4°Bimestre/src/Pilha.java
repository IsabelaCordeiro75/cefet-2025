import java.util.ArrayList;

public class Pilha<T> {
    private ArrayList<T> elementos;

    public Pilha() {
        elementos = new ArrayList<>();
    }

    public void adicionar(T valor) {
        elementos.add(valor);
    }

    public T remover() {
        if (!vazia()) {
            return elementos.remove(elementos.size() - 1);
        }
        throw new IllegalStateException("Pilha vazia");
    }

    public boolean vazia() {
        return elementos.isEmpty();
    }

    public T espiar() {
        if (!vazia()) {
            return elementos.get(elementos.size() - 1);
        }
        throw new IllegalStateException("Pilha vazia");
    }
}
