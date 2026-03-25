import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scan = null;
        FileWriter escritor = null;

        try {
            File file = new File("notas.txt");
            escritor = new FileWriter("relatorio.txt");
            scan = new Scanner(file);

            while (scan.hasNextLine()) {
                String leitor = scan.nextLine();

                String[] listatexto = leitor.split(";");
                escritor.write("-->Nome: " + listatexto[0] + "\n");
                float media = (Float.parseFloat(listatexto[1]) + Float.parseFloat(listatexto[2]) + Float.parseFloat(listatexto[3]))/3;

                escritor.write("-->Média: " + media + "\n");
                escritor.write("\n");
            }
        } catch (Exception e) {
            System.out.println(e);

        } finally {
            System.out.println("Obrigado por usar o programa!");
            
            scan.close();
            escritor.close();
        }
            
        
    }
}
