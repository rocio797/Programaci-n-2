// Clase principal para prueba
import java.util.ArrayList;
import java.util.List;

public class KataAnimales {
    public static void main(String[] args) {
        // Lista polimórfica de animales
        List<Animal> animales = new ArrayList<>();
        animales.add(new Perro("Fido"));
        animales.add(new Gato("Milo"));
        animales.add(new Vaca("Lola"));
        animales.add(new Perro("Rex"));
        animales.add(new Gato("Mimi"));
        animales.add(new Vaca("Margarita"));
        
        System.out.println("=== ZOOLÓGICO POLIMÓRFICO ===");
        // Polimorfismo - cada animal hace su sonido específico
        for (Animal animal : animales) {
            animal.describirAnimal();
            animal.hacerSonido(); // Comportamiento polimórfico
            
            // Downcasting para métodos específicos
            if (animal instanceof Perro) {
                ((Perro) animal).moverCola();
            } else if (animal instanceof Gato) {
                ((Gato) animal).ronronear();
            } else if (animal instanceof Vaca) {
                ((Vaca) animal).darLeche();
            }
            System.out.println("--------------------");
        }
        
        // Ejemplo adicional: tratamiento uniforme de diferentes tipos
        System.out.println("=== GRANJA SONORA ===");
        for (Animal animal : animales) {
            System.out.print("En la granja tenemos a " + animal.getNombre() + ". Y ");
            animal.hacerSonido();
        }
        
        // Contar tipos de animales usando instanceof
        System.out.println("\n=== CENSO ANIMAL ===");
        int perros = 0, gatos = 0, vacas = 0;
        for (Animal animal : animales) {
            if (animal instanceof Perro) {
                perros++;
            } else if (animal instanceof Gato) {
                gatos++;
            } else if (animal instanceof Vaca) {
                vacas++;
            }
        }
        System.out.println("Perros: " + perros);
        System.out.println("Gatos: " + gatos);
        System.out.println("Vacas: " + vacas);
        System.out.println("Total de animales: " + animales.size());
    }
}