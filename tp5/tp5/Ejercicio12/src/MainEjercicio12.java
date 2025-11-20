public class MainEjercicio12 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 12: Impuesto - Contribuyente - Calculadora (Dependencia de Uso) ===");
        
        // Crear contribuyente e impuesto
        Contribuyente contribuyente = new Contribuyente("Empresa S.A.", "30-12345678-9");
        Impuesto impuesto = new Impuesto(100000.0, contribuyente);
        
        // Crear calculadora
        Calculadora calculadora = new Calculadora();
        
        // USAR dependencia de uso - el impuesto se pasa como parámetro
        calculadora.calcular(impuesto);                 // Dependencia de uso
        calculadora.calcularConRetencion(impuesto, 15); // Dependencia de uso
        calculadora.generarReporte(impuesto);           // Dependencia de uso
        
        System.out.println("\n Verificación de DEPENDENCIA DE USO:");
        System.out.println(" Calculadora NO almacena el impuesto como atributo");
        System.out.println(" Impuesto se usa temporalmente como parámetro");
        System.out.println(" Múltiples métodos pueden usar el mismo objeto temporalmente");
        
        // Probar con otro impuesto
        Contribuyente contribuyente2 = new Contribuyente("Juan Pérez", "20-87654321-0");
        Impuesto impuesto2 = new Impuesto(50000.0, contribuyente2);
        calculadora.calcular(impuesto2);
    }
}