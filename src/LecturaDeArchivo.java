import java.io.*;
import java.util.List;


public class LecturaDeArchivo {


//Datos que vamos a leer
        public static void leerNombres (String archivo){
            try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {

                String linea;

                // El bucle estándar de lectura
                while ((linea = br.readLine()) != null) {
                    System.out.println("Nombre: " + linea);
                }

            } catch (IOException e) {
                System.out.println("Error leyendo el archivo: " + e.getMessage());
            }
        }
    }

