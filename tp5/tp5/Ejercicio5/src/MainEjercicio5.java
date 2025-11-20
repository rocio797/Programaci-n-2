public class MainEjercicio5 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 5: Computadora - PlacaMadre - Propietario ===");
        
        Computadora computadora = new Computadora("Dell", "SN123456", "B450", "AMD");
        Propietario propietario = new Propietario("Pedro Martínez", "38123456");
        
        propietario.setComputadora(computadora);
        
        System.out.println("Propietario: " + propietario.getNombre());
        System.out.println("Computadora: " + propietario.getComputadora().getMarca());
        System.out.println("Placa Madre: " + propietario.getComputadora().getPlacaMadre());
        
        // La placa madre no puede existir sin la computadora (composición)
        // PlacaMadre placaSola = new PlacaMadre("Z690", "Intel"); // Esto sería incorrecto conceptualmente
    }
}