// Clase principal para prueba
import java.util.ArrayList;
import java.util.List;

public class KataEmpleados {
    public static void main(String[] args) {
        // Lista polimórfica de empleados
        List<Empleado> empleados = new ArrayList<>();
        empleados.add(new EmpleadoPlanta("Juan Pérez", "EMP001", 50000, 5));
        empleados.add(new EmpleadoTemporal("María García", "EMP002", 500, 160));
        empleados.add(new EmpleadoPlanta("Carlos López", "EMP003", 45000, 2));
        empleados.add(new EmpleadoTemporal("Ana Martínez", "EMP004", 450, 120));
        
        int contadorPlanta = 0;
        int contadorTemporal = 0;
        double totalSueldos = 0;
        
        System.out.println("=== NÓMINA DE EMPLEADOS ===");
        // Polimorfismo - cada empleado calcula su sueldo específico
        for (Empleado empleado : empleados) {
            empleado.mostrarInfoBasica();
            double sueldo = empleado.calcularSueldo();
            System.out.println("Sueldo: $" + sueldo);
            totalSueldos += sueldo;
            
            // Uso de instanceof para clasificar empleados
            if (empleado instanceof EmpleadoPlanta) {
                contadorPlanta++;
                System.out.println("Tipo: Empleado de Planta");
            } else if (empleado instanceof EmpleadoTemporal) {
                contadorTemporal++;
                System.out.println("Tipo: Empleado Temporal");
            }
            System.out.println("--------------------");
        }
        
        System.out.println("\n=== RESUMEN ===");
        System.out.println("Empleados de planta: " + contadorPlanta);
        System.out.println("Empleados temporales: " + contadorTemporal);
        System.out.println("Total de sueldos: $" + totalSueldos);
        
        // Ejemplo de downcasting seguro
        System.out.println("\n=== DOWNCASTING SEGURO ===");
        Empleado primerEmpleado = empleados.get(0);
        if (primerEmpleado instanceof EmpleadoPlanta) {
            EmpleadoPlanta empleadoPlanta = (EmpleadoPlanta) primerEmpleado; // Downcasting seguro
            System.out.println("Downcasting exitoso:");
            System.out.println("Sueldo base: $" + empleadoPlanta.getSueldoBase());
            System.out.println("Años de antigüedad: " + empleadoPlanta.getAnosAntiguedad());
        }
        
        // Verificación con instanceof para todos los empleados
        System.out.println("\n=== VERIFICACIÓN CON INSTANCEOF ===");
        for (Empleado emp : empleados) {
            if (emp instanceof EmpleadoPlanta) {
                System.out.println(emp.getNombre() + " es un Empleado de Planta");
            } else if (emp instanceof EmpleadoTemporal) {
                System.out.println(emp.getNombre() + " es un Empleado Temporal");
            }
        }
    }
}