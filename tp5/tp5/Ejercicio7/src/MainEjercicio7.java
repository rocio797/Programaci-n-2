public class MainEjercicio7 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 7: Vehículo - Motor - Conductor ===");
        
        Motor motor = new Motor("V6", "MTR123456");
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota Hilux", motor);
        Conductor conductor = new Conductor("Roberto Silva", "B12345678");
        
        conductor.setVehiculo(vehiculo);
        
        System.out.println("Conductor: " + conductor.getNombre());
        System.out.println("Vehículo: " + conductor.getVehiculo().getModelo());
        System.out.println("Motor: " + conductor.getVehiculo().getMotor());
        System.out.println("Patente: " + conductor.getVehiculo().getPatente());
        
        // El motor puede existir independientemente
        Motor motorSolo = new Motor("V8", "MTR789012");
        System.out.println("Motor independiente: " + motorSolo);
    }
}