public class Calculadora {
    // DEPENDENCIA DE USO: usa Impuesto temporalmente como parámetro
    
    public void calcular(Impuesto impuesto) {
        double iva = impuesto.getMonto() * 0.21;
        double total = impuesto.getMonto() + iva;
        
        System.out.println(" Cálculo de Impuestos para: " + impuesto.getContribuyente().getNombre());
        System.out.println("   Monto base: $" + impuesto.getMonto());
        System.out.println("   IVA (21%): $" + iva);
        System.out.println("   Total a pagar: $" + total);
    }
    
    public void calcularConRetencion(Impuesto impuesto, double porcentajeRetencion) {
        double retencion = impuesto.getMonto() * (porcentajeRetencion / 100);
        double total = impuesto.getMonto() - retencion;
        
        System.out.println("  Cálculo con retención:");
        System.out.println("   Monto: $" + impuesto.getMonto());
        System.out.println("   Retención (" + porcentajeRetencion + "%): $" + retencion);
        System.out.println("   Neto a pagar: $" + total);
    }
    
    public void generarReporte(Impuesto impuesto) {
        System.out.println("  Reporte Fiscal:");
        System.out.println("   Contribuyente: " + impuesto.getContribuyente().getNombre());
        System.out.println("   CUIT: " + impuesto.getContribuyente().getCuit());
        System.out.println("   Monto impuesto: $" + impuesto.getMonto());
    }
}