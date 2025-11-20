public class GeneradorQR {
    // DEPENDENCIA DE CREACIÓN: crea CódigoQR internamente
    
    public void generar(String valor, Usuario usuario) {
        // CREA el código QR internamente - DEPENDENCIA DE CREACIÓN
        CodigoQR qr = new CodigoQR(valor, usuario);
        
        System.out.println("✅ Código QR generado exitosamente");
        qr.mostrarQR();
        
        // El objeto qr NO se almacena como atributo de la clase
        // Solo existe durante la ejecución de este método
    }
    
    public void generarConFormato(String valor, Usuario usuario, String formato) {
        // CREA el código QR internamente
        CodigoQR qr = new CodigoQR(valor + "|formato:" + formato, usuario);
        
        System.out.println(" Código QR con formato generado:");
        System.out.println("   Formato: " + formato);
        qr.mostrarQR();
    }
    
    public void generarMultiples(Usuario usuario, String... valores) {
        System.out.println(" Generando múltiples códigos QR para: " + usuario.getNombre());
        
        for (int i = 0; i < valores.length; i++) {
            // CREA múltiples códigos QR internamente
            CodigoQR qr = new CodigoQR("QR_" + (i + 1) + "_" + valores[i], usuario);
            System.out.println("   " + (i + 1) + ". " + qr.getValor());
        }
        
        System.out.println( + valores.length + " códigos QR generados");
    }
}