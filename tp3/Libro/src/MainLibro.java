
public class MainLibro {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien años de soledad", "Gabriel García Márquez", 1967);
        
        libro1.mostrarInfo();
        
        // Intentar modificar con valor inválido
        libro1.setAñoPublicacion(-100);
        
        // Modificar con valor válido
        libro1.setAñoPublicacion(1970);
        
        libro1.mostrarInfo();
    }
}