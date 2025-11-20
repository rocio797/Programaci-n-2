import java.util.List;

public class Main {
    public static void main(String[] args) {
        // 1. Crear una biblioteca
        System.out.println("=== CREANDO BIBLIOTECA ===");
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");
        
        // 2. Crear al menos tres autores
        System.out.println("\n=== CREANDO AUTORES ===");
        Autor autor1 = new Autor("A001", "Gabriel García Márquez", "Colombiana");
        Autor autor2 = new Autor("A002", "Isabel Allende", "Chilena");
        Autor autor3 = new Autor("A003", "Jorge Luis Borges", "Argentina");
        Autor autor4 = new Autor("A004", "Mario Vargas Llosa", "Peruana");
        
        autor1.mostrarInfo();
        autor2.mostrarInfo();
        autor3.mostrarInfo();
        
        // 3. Agregar 5 libros asociados a los autores
        System.out.println("\n=== AGREGANDO LIBROS ===");
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, autor1);
        biblioteca.agregarLibro("ISBN002", "El amor en los tiempos del cólera", 1985, autor1);
        biblioteca.agregarLibro("ISBN003", "La casa de los espíritus", 1982, autor2);
        biblioteca.agregarLibro("ISBN004", "Ficciones", 1944, autor3);
        biblioteca.agregarLibro("ISBN005", "El aleph", 1949, autor3);
        
        // Intentar agregar libro con ISBN duplicado
        biblioteca.agregarLibro("ISBN001", "Libro duplicado", 2000, autor4);
        
        System.out.println("\n");
        
        // 4. Listar todos los libros con su información y la del autor
        System.out.println("=== LISTADO COMPLETO DE LIBROS ===");
        biblioteca.listarLibros();
        
        // 5. Buscar un libro por su ISBN y mostrar su información
        System.out.println("=== BÚSQUEDA POR ISBN ===");
        Libro libroEncontrado = biblioteca.buscarLibroPorIsbn("ISBN003");
        if (libroEncontrado != null) {
            System.out.println("Libro encontrado:");
            libroEncontrado.mostrarInfo();
        }
        
        // 6. Filtrar y mostrar los libros publicados en un año específico
        System.out.println("=== FILTRADO POR AÑO 1944 ===");
        List<Libro> libros1944 = biblioteca.filtrarLibrosPorAnio(1944);
        if (libros1944.isEmpty()) {
            System.out.println("No hay libros publicados en 1944");
        } else {
            for (Libro libro : libros1944) {
                libro.mostrarInfo();
            }
        }
        
        // 7. Eliminar un libro por su ISBN y listar los libros restantes
        System.out.println("=== ELIMINACIÓN DE LIBRO ===");
        biblioteca.eliminarLibro("ISBN002");
        System.out.println("Lista después de eliminar:");
        biblioteca.listarLibros();
        
        // 8. Mostrar la cantidad total de libros en la biblioteca
        System.out.println("=== CANTIDAD TOTAL DE LIBROS ===");
        System.out.println("Total de libros en la biblioteca: " + biblioteca.obtenerCantidadLibros());
        
        // 9. Listar todos los autores de los libros disponibles en la biblioteca
        System.out.println("=== AUTORES DISPONIBLES ===");
        biblioteca.mostrarAutoresDisponibles();
        
        // Operaciones adicionales para demostrar la composición
        System.out.println("\n=== DEMOSTRACIÓN DE COMPOSICIÓN 1:N ===");
        demostrarComposicion();
    }
    
    private static void demostrarComposicion() {
        // Crear una biblioteca temporal para demostrar la composición
        Biblioteca bibliotecaTemp = new Biblioteca("Biblioteca Temporal");
        Autor autorTemp = new Autor("TEMP01", "Autor Temporal", "Nacionalidad Temp");
        
        // Agregar libros (se crean dentro de la biblioteca - composición)
        bibliotecaTemp.agregarLibro("TEMP001", "Libro Temporal 1", 2020, autorTemp);
        bibliotecaTemp.agregarLibro("TEMP002", "Libro Temporal 2", 2021, autorTemp);
        
        System.out.println("Antes de eliminar la biblioteca:");
        bibliotecaTemp.listarLibros();
        
        // Al "eliminar" la biblioteca (dejando que el garbage collector actúe),
        // todos sus libros dejan de existir - esto demuestra la composición
        System.out.println("La biblioteca temporal y todos sus libros serán eliminados...");
        // En un caso real, aquí se llamaría a un método de limpieza o se dejaría
        // que el garbage collector elimine todo el objeto biblioteca y sus libros
    }
}