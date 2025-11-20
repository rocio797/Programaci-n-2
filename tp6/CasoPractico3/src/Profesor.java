import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Profesor {
    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos;
    
    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.cursos = new ArrayList<>();
    }
    
    // Método para agregar curso manteniendo la coherencia bidireccional
    public void agregarCurso(Curso curso) {
        if (curso == null) {
            throw new IllegalArgumentException("El curso no puede ser nulo");
        }
        
        // Evitar duplicados y recursión infinita
        if (!cursos.contains(curso) && curso.getProfesor() != this) {
            cursos.add(curso);
            // Sincronizar el lado del curso (evitando recursión)
            if (curso.getProfesor() != this) {
                curso.setProfesor(this);
            }
        }
    }
    
    // Método para eliminar curso manteniendo la coherencia bidireccional
    public void eliminarCurso(Curso curso) {
        if (curso != null && cursos.contains(curso)) {
            cursos.remove(curso);
            // Sincronizar el lado del curso
            if (curso.getProfesor() == this) {
                curso.setProfesor(null);
            }
        }
    }
    
    // Listar cursos del profesor
    public void listarCursos() {
        if (cursos.isEmpty()) {
            System.out.println("El profesor " + nombre + " no tiene cursos asignados.");
            return;
        }
        
        System.out.println("=== CURSOS DEL PROFESOR " + nombre.toUpperCase() + " ===");
        for (Curso curso : cursos) {
            System.out.println("Código: " + curso.getCodigo() + " - Nombre: " + curso.getNombre());
        }
    }
    
    // Mostrar información completa del profesor
    public void mostrarInfo() {
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Cantidad de cursos: " + cursos.size());
        System.out.println("-----------------------------------");
    }
    
    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public List<Curso> getCursos() { 
        return Collections.unmodifiableList(cursos); 
    }
    
    @Override
    public String toString() {
        return "Profesor{id='" + id + "', nombre='" + nombre + "', especialidad='" + especialidad + 
               "', cursos=" + cursos.size() + "}";
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Profesor profesor = (Profesor) obj;
        return id.equals(profesor.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
}