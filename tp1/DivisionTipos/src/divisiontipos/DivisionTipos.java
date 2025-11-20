
package divisiontipos;

/**
 *
 * @author David
 */
import java.util.Scanner;

public class DivisionTipos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Ingresa el primer numero: ");
        int num1 = scanner.nextInt();
        
        System.out.print("Ingresa el segundo numero: ");
        int num2 = scanner.nextInt();
        
        // División con enteros (trunca decimales)
        int divisionEntera = num1 / num2;
        System.out.println("Division con enteros: " + divisionEntera);
        
        // División con doubles (mantiene decimales)
        double divisionDecimal = (double) num1 / num2;
        System.out.println("Division con decimales: " + divisionDecimal);
        
        scanner.close();
    }
}
