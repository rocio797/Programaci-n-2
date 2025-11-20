public class CodigoQR {
    private String valor;
    private Usuario usuario;
    
    public CodigoQR(String valor, Usuario usuario) {
        this.valor = valor;
        this.usuario = usuario;
    }
    
    public String getValor() { return valor; }
    public Usuario getUsuario() { return usuario; }
    
    public void mostrarQR() {
        System.out.println(" Código QR generado:");
        System.out.println("   Valor: " + valor);
        System.out.println("   Usuario: " + usuario.getNombre());
        System.out.println("   [Simulación de código QR con datos codificados]");
    }
    
    @Override
    public String toString() {
        return "CodigoQR{valor='" + valor + "', usuario=" + usuario.getNombre() + "}";
    }
}