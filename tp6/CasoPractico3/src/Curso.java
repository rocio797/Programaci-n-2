public class Curso {
    private String codigo;
    private String nombre;
    private Profesor profesor;
    
    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.profesor = null; // Inicialmente sin profesor
    }
    
    // Método CRÍTICO para mantener la coherencia bidireccional
    public void setProfesor(Profesor nuevoProfesor) {
        // Si es el mismo profesor, no hacer nada (evita recursión)
        if (this.profesor == nuevoProfesor) {
            return;
        }
        
        // Si tenía un profesor anterior, eliminarse de su lista
        Profesor profesorAnterior = this.profesor;
        if (profesorAnterior != null) {
            profesorAnterior.eliminarCurso(this);
        }
        
        // Establecer el nuevo profesor
        this.profesor = nuevoProfesor;
        
        // Añadirse al nuevo profesor (si no es nulo y evitando recursión)
        if (nuevoProfesor != null && !nuevoProfesor.getCursos().contains(this)) {
            nuevoProfesor.agregarCurso(this);
        }
    }
    
    // Mostrar información del curso
    public void mostrarInfo() {
        System.out.println("Código: " + codigo);
        System.out.println("Nombre: " + nombre);
        if (profesor != null) {
            System.out.println("Profesor: " + profesor.getNombre() + " (" + profesor.getEspecialidad() + ")");
        } else {
            System.out.println("Profesor: No asignado");
        }
        System.out.println("-----------------------------------");
    }
    
    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public Profesor getProfesor() { return profesor; }
    
    @Override
    public String toString() {
        String profesorNombre = (profesor != null) ? profesor.getNombre() : "Sin profesor";
        return "Curso{codigo='" + codigo + "', nombre='" + nombre + "', profesor=" + profesorNombre + "}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Curso curso = (Curso) obj;
        return codigo.equals(curso.codigo);
    }
    
    @Override
    public int hashCode() {
        return codigo.hashCode();
    }
}