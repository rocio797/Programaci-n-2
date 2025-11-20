// Subclase Vaca
public class Vaca extends Animal {
    public Vaca(String nombre) {
        super(nombre, "Vaca");
    }
    
    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Muuu! ¡Muuu!");
    }
    
    // Método específico de Vaca
    public void darLeche() {
        System.out.println(nombre + " está dando leche");
    }
}