public class Impuesto {
    private double monto;
    private Contribuyente contribuyente;
    
    public Impuesto(double monto, Contribuyente contribuyente) {
        this.monto = monto;
        this.contribuyente = contribuyente;
    }
    
    public double getMonto() { return monto; }
    public Contribuyente getContribuyente() { return contribuyente; }
    
    public void setMonto(double monto) {
        this.monto = monto;
    }
    
    @Override
    public String toString() {
        return "Impuesto{monto=" + monto + ", contribuyente=" + contribuyente.getNombre() + "}";
    }
}