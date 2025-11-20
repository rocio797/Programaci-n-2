package sistemaecommerce.modelos;

import sistemaecommerce.interfaces.Notificable;

public class Cliente implements Notificable {
    private String nombre;
    private String email;
    
    public Cliente(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
    }
    
    @Override
    public void notificarCambioEstado(Pedido pedido, String nuevoEstado) {
        System.out.println("Notificación para " + nombre + ": El pedido cambió a estado: " + nuevoEstado);
        System.out.println("Total del pedido: $" + pedido.calcularTotal());
    }
    
    // Getters
    public String getNombre() { return nombre; }
    public String getEmail() { return email; }
}