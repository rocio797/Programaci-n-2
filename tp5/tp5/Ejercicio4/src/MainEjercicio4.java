public class MainEjercicio4 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 4: TarjetaDeCrédito - Cliente - Banco ===");
        
        Banco banco = new Banco("Banco Nacional", "30-12345678-9");
        TarjetaDeCredito tarjeta = new TarjetaDeCredito("1234-5678-9012-3456", "12/25", banco);
        Cliente cliente = new Cliente("María Rodríguez", "27123456");
        
        cliente.setTarjeta(tarjeta);
        
        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Tarjeta: " + cliente.getTarjeta().getNumero());
        System.out.println("Banco: " + cliente.getTarjeta().getBanco().getNombre());
        
        // Verificar relación bidireccional
        System.out.println("Misma tarjeta: " + (cliente.getTarjeta() == tarjeta));
        System.out.println("Mismo cliente: " + (tarjeta.getCliente() == cliente));
    }
}