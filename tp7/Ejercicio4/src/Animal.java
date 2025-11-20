// Clase base Animal
public class Animal {
    protected String nombre;
    protected String tipo;
    
    public Animal(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }
    
    // Método que será sobrescrito en subclases
    public void hacerSonido() {
        System.out.println("Sonido genérico de animal");
    }
    
    // Método concreto que puede ser usado por todas las subclases
    public void describirAnimal() {
        System.out.println(nombre + " es un/a " + tipo);
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getTipo() {
        return tipo;
    }
}