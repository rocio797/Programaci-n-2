// Clase abstracta Empleado
public abstract class Empleado {
    protected String nombre;
    protected String id;
    
    public Empleado(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }
    
    // Método abstracto - implementación específica en subclases
    public abstract double calcularSueldo();
    
    public String getNombre() {
        return nombre;
    }
    
    public String getId() {
        return id;
    }
    
    // Método concreto para mostrar información básica
    public void mostrarInfoBasica() {
        System.out.println("ID: " + id + ", Nombre: " + nombre);
    }
}