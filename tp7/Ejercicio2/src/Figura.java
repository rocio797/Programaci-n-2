// Clase abstracta Figura
public abstract class Figura {
    protected String nombre;
    
    public Figura(String nombre) {
        this.nombre = nombre;
    }
    
    // Método abstracto - debe implementarse en subclases
    public abstract double calcularArea();
    
    // Método concreto - implementación compartida
    public void mostrarNombre() {
        System.out.println("Figura: " + nombre);
    }
    
    public String getNombre() {
        return nombre;
    }
}