public class MainEjercicio8 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 8: Documento - FirmaDigital - Usuario ===");
        
        Documento documento = new Documento(
            "Contrato de Servicios", 
            "Este contrato establece los términos y condiciones...",
            "a1b2c3d4e5f6",
            "2024-03-15"
        );
        
        Usuario usuario = new Usuario("Dr. Alejandro Morales", "alejandro.morales@empresa.com");
        
        documento.getFirmaDigital().setUsuario(usuario);
        
        System.out.println("Documento: " + documento);
        System.out.println("Firma Digital: " + documento.getFirmaDigital());
        System.out.println("Usuario de la firma: " + documento.getFirmaDigital().getUsuario());
        
        // La firma digital no puede existir sin el documento (composición)
        // Pero el usuario existe independientemente (agregación)
        System.out.println("Usuario independiente: " + usuario);
    }
}