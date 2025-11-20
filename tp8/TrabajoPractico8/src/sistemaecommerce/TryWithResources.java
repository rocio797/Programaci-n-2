package sistemaecommerce;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class TryWithResources {
    public static void main(String[] args) {
        String nombreArchivo = "datos.txt";
        
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            int contador = 0;
            
            while ((linea = br.readLine()) != null) {
                contador++;
                System.out.println("Línea " + contador + ": " + linea);
            }
            
            System.out.println("Total de líneas leídas: " + contador);
            
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}