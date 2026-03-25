

public class App {
    public static void main(String[] args) throws Exception {
        final int MAX = 3;

        int tamanhoLogico1 = 5;
        int tamanhoLogico2 = 0;

        int[] vetor = {10, 8, 1, 5, 6};

        int[] vetor2 = new int[MAX];

        
        inserir(20, 4, vetor, tamanhoLogico1);

        System.out.println("------------------------------------");

        inserir(20, 0, vetor2, tamanhoLogico2);
        inserir(21, 1, vetor2, tamanhoLogico2);
        inserir(22, 2, vetor2, tamanhoLogico2);
        inserir(23, 3, vetor2, tamanhoLogico2);

        imprimeVetor(vetor2);

        System.out.println("------------------------------------");

        procurar(5, vetor);
    }

    public static int inserir(int num, int pos, int[] vetor, int tamanhoLogico) {
        if (tamanhoLogico >= vetor.length){
            System.out.println("Vetor cheio, não é possível inserir novos elementos.");
            return tamanhoLogico;
        }

        if(pos >= 0 && pos < vetor.length){
            for (int i = vetor.length - 2; i >= pos; i--) {
                vetor[i+1] = vetor[i];
            }
            vetor[pos] = num;
        } 
        return tamanhoLogico + 1;
    }

    public static void procurar(int num, int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            if (vetor[i] == num){
                System.out.printf("--> Encontrei o número %d, na posição %d \n", vetor[i], i+1);
            }
        }
    }

    public static void imprimeVetor(int[] vetor) {
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf("POS %d: %d", i, vetor[i]);
            System.out.println();
        }
    }
}