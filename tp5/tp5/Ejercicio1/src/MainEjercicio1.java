public class MainEjercicio1 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: Pasaporte - Foto - Titular ===");
        
        Pasaporte pasaporte = new Pasaporte("A123456", "2024-01-15", "foto_pasaporte.jpg", "JPEG");
        Titular titular = new Titular("Ana García", "30123456");
        
        titular.setPasaporte(pasaporte);
        
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("Pasaporte: " + titular.getPasaporte().getNumero());
        System.out.println("Foto: " + titular.getPasaporte().getFoto());
        
        // Verificar relación bidireccional
        System.out.println("Mismo pasaporte: " + (titular.getPasaporte() == pasaporte));
        System.out.println("Mismo titular: " + (pasaporte.getTitular() == titular));
    }
}