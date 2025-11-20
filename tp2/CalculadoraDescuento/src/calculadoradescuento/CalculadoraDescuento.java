
package calculadoradescuento;

/**
 *
 * @author David
 */
import java.util.Scanner;

public class CalculadoraDescuento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingrese el precio del producto: ");
        double precio = scanner.nextDouble();
        
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        String categoria = scanner.next();
        
        double descuento = 0;
        
        switch (categoria.toUpperCase()) {
            case "A":
                descuento = 0.10;
                break;
            case "B":
                descuento = 0.15;
                break;
            case "C":
                descuento = 0.20;
                break;
            default:
                System.out.println("Categoría no válida");
                return;
        }
        
        double precioFinal = precio - (precio * descuento);
        
        System.out.println("Descuento aplicado: " + (descuento * 100) + "%");
        System.out.println("Precio final: " + precioFinal);
    }
}
