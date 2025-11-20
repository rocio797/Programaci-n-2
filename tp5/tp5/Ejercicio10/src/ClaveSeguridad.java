public class ClaveSeguridad {
    private String codigo;
    private String ultimaModificacion;
    
    public ClaveSeguridad(String codigo) {
        this.codigo = codigo;
        this.ultimaModificacion = java.time.LocalDate.now().toString();
    }
    
    public String getCodigo() { return codigo; }
    public String getUltimaModificacion() { return ultimaModificacion; }
    
    public void cambiarClave(String nuevaClave) {
        this.codigo = nuevaClave;
        this.ultimaModificacion = java.time.LocalDate.now().toString();
    }
    
    @Override
    public String toString() {
        return "ClaveSeguridad{últimaModificación='" + ultimaModificacion + "'}";
    }
}