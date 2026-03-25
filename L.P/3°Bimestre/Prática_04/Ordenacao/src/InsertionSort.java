import java.util.Arrays;

public class InsertionSort{
    public static void sort(int[] vet) {
        int tam = arr.length, passos = 0;

        for(int i = 1; i < tam; i++){
            passos ++;
            int chave = vet[i];
            int j = i - 1;

            while(j >= 0 && vet[j] > chave){
                vet[j + 1] = vet[j];
                j = j - 1;
            }
            vet[j + 1] = chave;
        }
    }
    System.out.println("Passos: "+ passos);
}

public static void main(String[] args)