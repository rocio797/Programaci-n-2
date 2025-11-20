package sistemaecommerce.interfaces;

public interface PagoConDescuento extends Pago {
    double aplicarDescuento(double monto);
}