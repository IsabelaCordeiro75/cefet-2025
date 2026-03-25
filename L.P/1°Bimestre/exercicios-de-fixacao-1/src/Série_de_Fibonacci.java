public class Série_de_Fibonacci {
    public static void main(String[] args) {
        int n1 = 1, n2 = 1;
        int cont = 2;

        System.out.print(n1 + " ," + n2);

        while (cont < 30) 
        {
            int prox = n1 + n2;
            System.out.print(", " + prox);

            n1 = n2;
            n2 = prox;
            cont++;
        }
    }
}

