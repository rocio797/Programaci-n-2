
public class MainNaveEspacial {
    public static void main(String[] args) {
        NaveEspacial nave1 = new NaveEspacial("Explorer-1", 50);
        
        nave1.mostrarEstado();
        
        // Intentar avanzar sin suficiente combustible
        nave1.avanzar(100);
        
        // Recargar combustible
        nave1.recargarCombustible(30);
        
        // Intentar recargar más del límite
        nave1.recargarCombustible(50);
        
        // Avanzar correctamente
        nave1.avanzar(50);
        
        nave1.mostrarEstado();
    }
}