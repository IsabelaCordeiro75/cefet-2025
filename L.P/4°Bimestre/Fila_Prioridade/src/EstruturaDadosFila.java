import java.util.ArrayList;
import java.util.NoSuchElementException;

/**
 * Implementação de uma Fila (Queue) genérica, baseada em Vetor.
 * Esta implementação usa a classe Vetor<T> que fizemos anteriormente
 * por "Composição".
 *
 * @param <T> O tipo de elemento que esta fila irá armazenar.
 */
public class EstruturaDadosFila<T> {

    // --- Atributo ---
    // A Fila "TEM UM" Vetor. Ela não "É UM" Vetor.
    private ArrayList<T> elementos;
    /**
     * Construtor
     * Simplesmente inicializa o nosso vetor interno.
     */
    public EstruturaDadosFila(int capacidadeInicial) {
        this.elementos = new ArrayList<>(capacidadeInicial);
    }

    /**
     * Construtor Padrão (boa prática)
     * Se o usuário não disser o tamanho, começamos com 10.
     */
    public EstruturaDadosFila() {
        this(10); // Chama o outro construtor com o valor 10
    }

    // --- MÉTODOS DO "CONTRATO" DA FILA ---
    /**
     * ENFILEIRAR (Enqueue)
     * Adiciona um elemento ao FINAL da fila.
     * Custo: O(1) Amortizado (graças ao nosso Vetor<T>)
     *
     * @param elemento O item a ser adicionado.
     */
    public void enfileirar(T elemento) {
        // Como o nosso Vetor<T> já tem um método .adicionar()
        // que coloca no final, nosso trabalho aqui é fácil!
        System.out.println("Enfileirando: "+ "\u001B[33m" + elemento + "\u001B[0m");
        this.elementos.add(elemento);
    }

    /**
     * DESENFILEIRAR (Dequeue)
     * Remove e retorna o elemento do INÍCIO da fila.
     * Custo: O(N) - Este é o nosso "Calcanhar de Aquiles"!
     *
     * @return O elemento do início da fila.
     */
    public T desenfileirar() {
        if (this.estaVazia()) {
            throw new NoSuchElementException("A fila esta vazia. Nao e possível desenfileirar.");
        }

        // Nosso Vetor<T> já tem um método .remover(posicao).
        // Para a Fila, queremos SEMPRE remover da posição ZERO.
        T elementoRemovido = this.elementos.remove(0);
        System.out.println("Desenfileirando: " + "\u001B[33m" + elementoRemovido + "\u001B[0m");
        return elementoRemovido;
    }

    /**
     * ESPIAR (Peek)
     * Retorna o elemento do INÍCIO da fila, sem removê-lo.
     * Custo: O(1)
     *
     * @return O elemento do início da fila.
     */
    public T espiar() {
        if (this.estaVazia()) {
            return null;
        }
        // Nosso Vetor<T> tem o .get(posicao) que é O(1).
        return this.elementos.get(0);
    }

    /**
     * ESTÁ VAZIA? (isEmpty)
     * Verifica se a fila contém elementos.
     * Custo: O(1)
     *
     * @return true se a fila estiver vazia.
     */
    public boolean estaVazia() {
        // Nosso Vetor<T> já controla o tamanhoLógico.
        return this.elementos.size() == 0;
    }

    /**
     * Método auxiliar para imprimir o estado da fila.
     */
    @Override
    public String toString() {
        return "Fila: " + this.elementos.toString();
    }
}