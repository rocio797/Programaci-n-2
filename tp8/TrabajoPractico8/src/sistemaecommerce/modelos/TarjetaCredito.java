package sistemaecommerce.modelos;

import sistemaecommerce.interfaces.PagoConDescuento;

public class TarjetaCredito implements PagoConDescuento {
    private String numeroTarjeta;
    private String titular;
    
    public TarjetaCredito(String numeroTarjeta, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
    }
    
    @Override
    public boolean procesarPago(double monto) {
        System.out.println("Procesando pago con tarjeta de crédito: $" + monto);
        return true;
    }
    
    @Override
    public double aplicarDescuento(double monto) {
        double descuento = monto * 0.05;
        return monto - descuento;
    }
}