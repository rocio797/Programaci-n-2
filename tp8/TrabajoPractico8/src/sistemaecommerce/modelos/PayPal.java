package sistemaecommerce.modelos;

import sistemaecommerce.interfaces.Pago;

public class PayPal implements Pago {
    private String email;
    
    public PayPal(String email) {
        this.email = email;
    }
    
    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal: $" + monto);
        return true;
    }
}