// Subclase Gato
public class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre, "Gato");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau! ¡Miau!");
    }
    
    // Método específico de Gato
    public void ronronear() {
        System.out.println(nombre + " está ronroneando... prrrr");
    }
}