// import java.util.Scanner;

import java.util.PriorityQueue;
import java.util.Queue;

public class App {
    public static void main(String[] args) throws Exception {
        Queue<Aviao> filaPrioridade = new PriorityQueue<>();

        System.out.println("--- INICIANDO MONITORAMENTO DOS AVIAO ---");

        filaPrioridade.add(new Aviao("Aviao 1", 3));

        filaPrioridade.add(new Aviao("Aviao 2", 1));

        filaPrioridade.add(new Aviao("Aviao 3", 4));

        filaPrioridade.add(new Aviao("Aviao 4", 2));

        Aviao prioridade = filaPrioridade.poll();
        System.out.println("Atendendo: " + prioridade.getNome() + " com prioridade " + prioridade.getPrioridade());

    }
}
