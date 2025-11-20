
public class MainGallina {
    public static void main(String[] args) {
        Gallina gallina1 = new Gallina(1, 0);
        Gallina gallina2 = new Gallina(2, 2);
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
        
        gallina1.ponerHuevo(); // No puede, es muy joven
        gallina1.envejecer();
        gallina1.envejecer(); // Ahora tiene 2 años
        
        gallina2.ponerHuevo();
        gallina2.ponerHuevo();
        gallina2.envejecer();
        
        gallina1.mostrarEstado();
        gallina2.mostrarEstado();
    }
}