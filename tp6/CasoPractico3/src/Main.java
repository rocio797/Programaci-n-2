public class Main {
    public static void main(String[] args) {
        // 1. Crear universidad
        System.out.println("=== CREANDO UNIVERSIDAD ===");
        Universidad universidad = new Universidad("Universidad Tecnológica Nacional");
        
        // 2. Crear al menos 3 profesores
        System.out.println("\n=== CREANDO PROFESORES ===");
        Profesor prof1 = new Profesor("P001", "Dr. Carlos Martínez", "Inteligencia Artificial");
        Profesor prof2 = new Profesor("P002", "Dra. Ana López", "Bases de Datos");
        Profesor prof3 = new Profesor("P003", "Mg. Pedro García", "Programación Orientada a Objetos");
        
        // 3. Crear 5 cursos
        System.out.println("\n=== CREANDO CURSOS ===");
        Curso curso1 = new Curso("C001", "Programación I");
        Curso curso2 = new Curso("C002", "Bases de Datos");
        Curso curso3 = new Curso("C003", "Algoritmos y Estructuras de Datos");
        Curso curso4 = new Curso("C004", "Inteligencia Artificial");
        Curso curso5 = new Curso("C005", "Programación II");
        
        // Agregar profesores y cursos a la universidad
        universidad.agregarProfesor(prof1);
        universidad.agregarProfesor(prof2);
        universidad.agregarProfesor(prof3);
        
        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);
        
        System.out.println("\n");
        
        // 4. Asignar profesores a cursos usando asignarProfesorACurso(...)
        System.out.println("=== ASIGNANDO PROFESORES A CURSOS ===");
        universidad.asignarProfesorACurso("C001", "P003"); // Pedro -> Programación I
        universidad.asignarProfesorACurso("C002", "P002"); // Ana -> Bases de Datos
        universidad.asignarProfesorACurso("C003", "P003"); // Pedro -> Algoritmos
        universidad.asignarProfesorACurso("C004", "P001"); // Carlos -> IA
        universidad.asignarProfesorACurso("C005", "P003"); // Pedro -> Programación II
        
        System.out.println("\n");
        
        // 5. Listar cursos con su profesor y profesores con sus cursos
        System.out.println("=== LISTADO DE CURSOS ===");
        universidad.listarCursos();
        
        System.out.println("\n=== LISTADO DE PROFESORES ===");
        universidad.listarProfesores();
        
        // Mostrar cursos específicos de cada profesor
        System.out.println("\n=== CURSOS POR PROFESOR ===");
        prof1.listarCursos();
        prof2.listarCursos();
        prof3.listarCursos();
        
        // 6. Cambiar el profesor de un curso y verificar que ambos lados quedan sincronizados
        System.out.println("\n=== CAMBIANDO PROFESOR DE CURSO ===");
        System.out.println("ANTES del cambio:");
        curso2.mostrarInfo();
        prof2.listarCursos();
        
        universidad.asignarProfesorACurso("C002", "P001"); // Cambiar Bases de Datos de Ana a Carlos
        
        System.out.println("\nDESPUÉS del cambio:");
        curso2.mostrarInfo();
        prof1.listarCursos();
        prof2.listarCursos();
        
        // 7. Remover un curso y confirmar que ya no aparece en la lista del profesor
        System.out.println("\n=== ELIMINANDO CURSO ===");
        System.out.println("Cursos de Pedro antes de eliminar:");
        prof3.listarCursos();
        
        universidad.eliminarCurso("C001"); // Eliminar Programación I
        
        System.out.println("Cursos de Pedro después de eliminar:");
        prof3.listarCursos();
        
        // 8. Remover un profesor y dejar profesor = null en sus cursos
        System.out.println("\n=== ELIMINANDO PROFESOR ===");
        System.out.println("Cursos antes de eliminar profesor:");
        universidad.listarCursos();
        
        universidad.eliminarProfesor("P002"); // Eliminar a Ana
        
        System.out.println("Cursos después de eliminar profesor:");
        universidad.listarCursos();
        
        // 9. Mostrar un reporte: cantidad de cursos por profesor
        System.out.println("\n=== REPORTE FINAL ===");
        universidad.generarReporteCursosPorProfesor();
        
        // Demostración adicional de la bidireccionalidad
        System.out.println("\n=== DEMOSTRACIÓN BIDIRECCIONALIDAD ===");
        demostrarBidireccionalidad();
    }
    
    private static void demostrarBidireccionalidad() {
        System.out.println("Creando ejemplo adicional para demostrar navegación bidireccional...");
        
        Profesor profesorDemo = new Profesor("DEMO01", "Profesor Demo", "Demo Especialidad");
        Curso cursoDemo = new Curso("DEMO01", "Curso Demo");
        
        // Establecer relación desde el profesor
        profesorDemo.agregarCurso(cursoDemo);
        System.out.println("Después de agregar curso desde profesor:");
        System.out.println("Curso conoce a profesor: " + (cursoDemo.getProfesor() != null));
        System.out.println("Profesor tiene curso: " + !profesorDemo.getCursos().isEmpty());
        
        // Verificar que se puede navegar en ambas direcciones
        System.out.println("\nNavegación bidireccional:");
        System.out.println("Del curso al profesor: " + cursoDemo.getProfesor().getNombre());
        System.out.println("Del profesor al curso: " + profesorDemo.getCursos().get(0).getNombre());
    }
}