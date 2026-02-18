import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class EscrituraDeArchivo {




    public static String escribirNombres(List<String> nombres) {
        // Datos que vamos a guardar pidiendo una lista de string
        Scanner sc=new Scanner(System.in);
        System.out.println("Como quieres llamar al archivo");
        String archivo=sc.nextLine();

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {

            for (String nombre : nombres) {
                bw.write(nombre);
                bw.newLine();
            }
            System.out.println();

        } catch (IOException e) {
            System.out.println("e.getMessage()");
        }
        return archivo;
    }
}

