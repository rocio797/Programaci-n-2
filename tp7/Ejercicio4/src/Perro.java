// Subclase Perro
public class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre, "Perro");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau! ¡Guau!");
    }
    
    // Método específico de Perro
    public void moverCola() {
        System.out.println(nombre + " está moviendo la cola felizmente");
    }
}