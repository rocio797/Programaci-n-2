
public class NaveEspacial {
    private String nombre;
    private double combustible;
    private final double COMBUSTIBLE_MAXIMO = 100.0;
    
    public NaveEspacial(String nombre, double combustible) {
        this.nombre = nombre;
        this.combustible = combustible;
    }
    
    public void despegar() {
        if (combustible >= 10) {
            combustible -= 10;
            System.out.println(nombre + " ha despegado. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para despegar");
        }
    }
    
    public void avanzar(double distancia) {
        double combustibleNecesario = distancia * 0.5;
        
        if (combustible >= combustibleNecesario) {
            combustible -= combustibleNecesario;
            System.out.println(nombre + " avanzó " + distancia + " unidades. Combustible restante: " + combustible);
        } else {
            System.out.println(nombre + " no tiene suficiente combustible para avanzar " + distancia + " unidades");
        }
    }
    
    public void recargarCombustible(double cantidad) {
        if (combustible + cantidad <= COMBUSTIBLE_MAXIMO) {
            combustible += cantidad;
            System.out.println(nombre + " recargó " + cantidad + " unidades de combustible. Total: " + combustible);
        } else {
            System.out.println("No se puede recargar, excedería el límite máximo de " + COMBUSTIBLE_MAXIMO);
        }
    }
    
    public void mostrarEstado() {
        System.out.println("=== Estado de " + nombre + " ===");
        System.out.println("Combustible: " + combustible + "/" + COMBUSTIBLE_MAXIMO);
    }
}