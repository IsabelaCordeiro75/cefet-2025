public class Main {
    public static void main(String[] args) {
        int[] vetor = {10, 8, 1, 5, 6};
        int[] vetor2 = new int[5];
    }

    public static void inserir (int num, int pos, int[] vetor){
        if(pos >= 0 && pos < vetor.length){
            for(int i = vetor.length - 1; i >= pos; i --){
                vetor[i + 1] = vetor[i];
            }
            vetor[pos] = num;
        }
        for()
    }
}
