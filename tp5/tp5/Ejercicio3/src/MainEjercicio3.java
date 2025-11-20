public class MainEjercicio3 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: Libro - Autor - Editorial ===");
        
        Autor autor = new Autor("Gabriel García Márquez", "Colombiana");
        Editorial editorial = new Editorial("Sudamericana", "Buenos Aires 123");
        Libro libro = new Libro("Cien años de soledad", "978-8437604947", autor, editorial);
        
        System.out.println("Libro: " + libro.getTitulo());
        System.out.println("Autor: " + libro.getAutor());
        System.out.println("Editorial: " + libro.getEditorial());
        
        // El autor y editorial existen independientemente
        System.out.println("Autor independiente: " + autor);
        System.out.println("Editorial independiente: " + editorial);
    }
}