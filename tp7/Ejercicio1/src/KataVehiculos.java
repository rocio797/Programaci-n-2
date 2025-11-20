// Clase principal para prueba
public class KataVehiculos {
    public static void main(String[] args) {
        // Instanciación directa
        Auto miAuto = new Auto("Toyota", "Corolla", 4);
        miAuto.mostrarInfo();
        
        System.out.println("\n--- Upcasting y Polimorfismo ---");
        // Upcasting implícito
        Vehiculo vehiculo = new Auto("Ford", "Focus", 5);
        vehiculo.mostrarInfo(); // Polimorfismo - se ejecuta mostrarInfo() de Auto
        
        // Ejemplo adicional
        Vehiculo[] vehiculos = {
            new Auto("Honda", "Civic", 4),
            new Auto("Chevrolet", "Cruze", 2)
        };
        
        System.out.println("\n--- Array de Vehículos ---");
        for (Vehiculo v : vehiculos) {
            v.mostrarInfo();
            System.out.println("--------------------");
        }
    }
}