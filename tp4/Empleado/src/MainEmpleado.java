public class MainEmpleado {
    public static void main(String[] args) {
        // Instanciar objetos usando diferentes constructores
        
        // Constructor con todos los parámetros
        Empleado empleado1 = new Empleado(1, "Ana García", "Desarrollador", 2500.0);
        Empleado empleado2 = new Empleado(2, "Carlos López", "Gerente", 4000.0);
        
        // Constructor con solo nombre y puesto (usa valores por defecto)
        Empleado empleado3 = new Empleado("María Rodríguez", "Analista");
        Empleado empleado4 = new Empleado("Pedro Martínez", "Diseñador");
        
        // Aplicar métodos actualizarSalario sobrecargados
        System.out.println("=== ANTES DEL AUMENTO ===");
        System.out.println(empleado1);
        
        // Usar versión con porcentaje
        empleado1.actualizarSalario(10.0); // 10% de aumento
        System.out.println("=== DESPUÉS DEL AUMENTO DEL 10% ===");
        System.out.println(empleado1);
        
        System.out.println("\n=== ANTES DEL AUMENTO ===");
        System.out.println(empleado2);
        
        // Usar versión con cantidad fija
        empleado2.actualizarSalario(500); // $500 de aumento
        System.out.println("=== DESPUÉS DEL AUMENTO DE $500 ===");
        System.out.println(empleado2);
        
        // Mostrar información de todos los empleados
        System.out.println("\n=== LISTA COMPLETA DE EMPLEADOS ===");
        System.out.println(empleado1);
        System.out.println(empleado2);
        System.out.println(empleado3);
        System.out.println(empleado4);
        
        // Mostrar total de empleados usando método estático
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.println("Total de empleados creados: " + Empleado.mostrarTotalEmpleados());
        
        // Demostrar encapsulamiento usando getters y setters
        System.out.println("\n=== DEMOSTRACIÓN ENCAPSULAMIENTO ===");
        System.out.println("Nombre del empleado 3: " + empleado3.getNombre());
        empleado3.setPuesto("Analista Senior");
        System.out.println("Nuevo puesto del empleado 3: " + empleado3.getPuesto());
    }
}