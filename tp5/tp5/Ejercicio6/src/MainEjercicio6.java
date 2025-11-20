public class MainEjercicio6 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 6: Reserva - Cliente - Mesa ===");
        
        Cliente cliente = new Cliente("Laura Fernández", "11-1234-5678");
        Mesa mesa = new Mesa(5, 4);
        Reserva reserva = new Reserva("2024-03-15", "20:30", cliente, mesa);
        
        System.out.println("Reserva: " + reserva);
        System.out.println("Cliente: " + reserva.getCliente());
        System.out.println("Mesa: " + reserva.getMesa());
        
        // El cliente y la mesa existen independientemente
        System.out.println("Cliente independiente: " + cliente);
        System.out.println("Mesa independiente: " + mesa);
    }
}