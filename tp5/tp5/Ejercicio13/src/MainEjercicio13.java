public class MainEjercicio13 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 13: GeneradorQR - Usuario - CódigoQR (Dependencia de Creación) ===");
        
        // Crear usuario
        Usuario usuario = new Usuario("Ana García", "ana.garcia@email.com");
        
        // Crear generador QR
        GeneradorQR generador = new GeneradorQR();
        
        // USAR dependencia de creación - el generador CREA CódigoQR internamente
        generador.generar("https://www.ejemplo.com/perfil/ana", usuario);
        
        System.out.println("\n--- Generación con formato ---");
        generador.generarConFormato("DATOS:123456", usuario, "PNG");
        
        System.out.println("\n--- Generación múltiple ---");
        generador.generarMultiples(usuario, "opcion1", "opcion2", "opcion3");
        
        System.out.println("\n  Verificación de DEPENDENCIA DE CREACIÓN:");
        System.out.println(" GeneradorQR CREA CódigoQR internamente con 'new'");
        System.out.println(" CódigoQR NO se almacena como atributo permanente");
        System.out.println(" Cada código existe solo durante la ejecución del método");
        System.out.println(" GeneradorQR conoce los detalles de construcción de CódigoQR");
        
        // Demostrar que no hay almacenamiento permanente
        System.out.println("\n  Demostración: Llamadas sucesivas crean objetos diferentes");
        generador.generar("primera_llamada", usuario);
        generador.generar("segunda_llamada", usuario);
    }
}