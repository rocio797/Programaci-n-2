public class MainEjercicio2 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: Celular - Batería - Usuario ===");
        
        Bateria bateria = new Bateria("Li-ion 4000", 4000);
        Celular celular = new Celular("123456789012345", "Samsung", "Galaxy S21", bateria);
        Usuario usuario = new Usuario("Carlos López", "35123456");
        
        usuario.setCelular(celular);
        
        System.out.println("Usuario: " + usuario.getNombre());
        System.out.println("Celular: " + usuario.getCelular().getMarca() + " " + usuario.getCelular().getModelo());
        System.out.println("Batería: " + usuario.getCelular().getBateria());
        
        // Verificar que la batería puede existir independientemente
        Bateria bateriaSola = new Bateria("Li-ion 3000", 3000);
        System.out.println("Batería independiente: " + bateriaSola);
    }
}