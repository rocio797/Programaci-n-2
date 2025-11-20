import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Biblioteca {
    private String nombre;
    private List<Libro> libros;
    
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }
    
    // COMPOSICIÓN 1:N: La biblioteca controla completamente el ciclo de vida de los libros
    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        if (isbn == null || titulo == null || autor == null) {
            throw new IllegalArgumentException("Parámetros no pueden ser nulos");
        }
        
        // Verificar si ya existe un libro con ese ISBN
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                System.out.println("Error: Ya existe un libro con ISBN " + isbn);
                return;
            }
        }
        
        // Crear y agregar el nuevo libro (composición)
        Libro nuevoLibro = new Libro(isbn, titulo, anioPublicacion, autor);
        libros.add(nuevoLibro);
        System.out.println("Libro agregado: " + titulo);
    }
    
    // Listar todos los libros usando for-each
    public void listarLibros() {
        if (libros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca '" + nombre + "'");
            return;
        }
        
        System.out.println("=== LIBROS EN BIBLIOTECA: " + nombre.toUpperCase() + " ===");
        for (Libro libro : libros) {
            libro.mostrarInfo();
        }
    }
    
    // Búsqueda lineal por ISBN
    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }
    
    // Eliminar libro por ISBN
    public boolean eliminarLibro(String isbn) {
        Libro libro = buscarLibroPorIsbn(isbn);
        if (libro != null) {
            libros.remove(libro);
            System.out.println("Libro eliminado: " + libro.getTitulo());
            return true;
        }
        System.out.println("Libro con ISBN " + isbn + " no encontrado.");
        return false;
    }
    
    // Obtener cantidad de libros
    public int obtenerCantidadLibros() {
        return libros.size();
    }
    
    // Filtrar libros por año usando for-each
    public List<Libro> filtrarLibrosPorAnio(int anio) {
        List<Libro> resultado = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                resultado.add(libro);
            }
        }
        return resultado;
    }
    
    // Mostrar autores disponibles (usando Set para evitar duplicados)
    public void mostrarAutoresDisponibles() {
        if (libros.isEmpty()) {
            System.out.println("No hay autores disponibles - la biblioteca está vacía");
            return;
        }
        
        Set<Autor> autoresUnicos = new HashSet<>();
        for (Libro libro : libros) {
            autoresUnicos.add(libro.getAutor());
        }
        
        System.out.println("=== AUTORES DISPONIBLES EN " + nombre.toUpperCase() + " ===");
        for (Autor autor : autoresUnicos) {
            autor.mostrarInfo();
        }
    }
    
    // Getter encapsulado (lista inmutable)
    public List<Libro> getLibros() {
        return Collections.unmodifiableList(libros);
    }
    
    public String getNombre() {
        return nombre;
    }
}