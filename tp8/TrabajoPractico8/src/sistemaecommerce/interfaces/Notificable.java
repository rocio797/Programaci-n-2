package sistemaecommerce.interfaces;

import sistemaecommerce.modelos.Pedido;

public interface Notificable {
    void notificarCambioEstado(Pedido pedido, String nuevoEstado);
}