
public class Gallina {
    private int idGallina;
    private int edad;
    private int huevosPuestos;
    
    public Gallina(int idGallina, int edad) {
        this.idGallina = idGallina;
        this.edad = edad;
        this.huevosPuestos = 0;
    }
    
    public void ponerHuevo() {
        if (edad >= 1) {
            huevosPuestos++;
            System.out.println("Gallina " + idGallina + " puso un huevo. Total: " + huevosPuestos);
        } else {
            System.out.println("Gallina " + idGallina + " es demasiado joven para poner huevos");
        }
    }
    
    public void envejecer() {
        edad++;
        System.out.println("Gallina " + idGallina + " ahora tiene " + edad + " años");
    }
    
    public void mostrarEstado() {
        System.out.println("=== Estado Gallina " + idGallina + " ===");
        System.out.println("Edad: " + edad + " años");
        System.out.println("Huevos puestos: " + huevosPuestos);
    }
}
