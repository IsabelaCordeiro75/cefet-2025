import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        EstruturaDadosVetor<String> tarefas = new EstruturaDadosVetor<>(10);
        int opc = 1;

        while(opc != 0){
            System.out.println("\u001B[35m\n--------------------MENU--------------------\u001B[0m");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Marcar tarefa como concluída");
            System.out.println("3 - Listar tarefas pendentes");
            System.out.println("0 - sair");
            System.out.print("\u001B[33m--> Digite a opção que deseja: \u001B[0m");
            opc = scan.nextInt();
            
            scan.nextLine();
            switch(opc){
                case 1:
                System.out.println("\u001B[35m\n---ADICIONAR TAREFA---\u001B[0m");
                System.out.print("Digite a tarefa que deseja adicionar: ");
                String tarefa = scan.nextLine();
                tarefas.adicionar(tarefa);
                System.out.println("\n\u001B[32mTarefa adicionada com sucesso!\u001B[0m");
                System.out.println("\n\n");
                break;

                case 2:
                System.out.println("\u001B[35m\n---MARCAR TAREFA COMO CONCLUÍDA---\u001B[0m");
                if (tarefas.estaVazio()) {
                    System.out.println("Nenhuma tarefa para marcar como concluída.\n\n");
                    break;
                }
                System.out.println("\u001B[33mTarefas pendentes:\u001B[0m");
                for (int i = 0; i < tarefas.getTamanho(); i ++) {
                    System.out.println((i + 1) + " - " + tarefas.obter(i));
                }
                System.out.println("\n----------------------------------");
                System.out.print("--> Digite o número da tarefa concluída: ");
                int posicao = scan.nextInt() - 1;
                scan.nextLine();
                try {
                    String removida = tarefas.remover(posicao);
                    System.out.println("\n\u001B[32mTarefa " + removida + " marcada como concluída e removida.\u001B[0m");
                } catch (IndexOutOfBoundsException e) {
                    System.out.println("\u001B[31mPosição inválida.\u001B[0m");
                }
                break;
                
                case 3:
                System.out.println("\u001B[35m\n---LISTAR TAREFAS PENDENTES---\u001B[0m");
                if(tarefas.estaVazio()){
                    System.out.println("Nenhuma tarefa pendente.");
                }
                else {
                    System.out.println("\u001B[33mTarefas pendentes: \u001B[0m");
                    for(int i = 0; i < tarefas.getTamanho(); i ++){
                        System.out.println((i + 1) + " - " + tarefas.obter(i));
                    }
                }
                break;
                
                case 0:
                System.out.println("\u001B[37mSaindo...\u001B[0m");
                break;
                default:
                System.out.println("\u001B[31mOpção invalida, tente novamente.\u001B[0m");
            }
            
        }
        scan.close();
    }

}
