public class Render {
    private String formato;
    private Proyecto proyecto;
    
    public Render(String formato, Proyecto proyecto) {
        this.formato = formato;
        this.proyecto = proyecto;
    }
    
    public String getFormato() { return formato; }
    public Proyecto getProyecto() { return proyecto; }
    
    public void ejecutarRender() {
        System.out.println("   Iniciando render...");
        System.out.println("   Proyecto: " + proyecto.getNombre());
        System.out.println("   Formato: " + formato);
        System.out.println("   Duración estimada: " + (proyecto.getDuracionMin() * 2) + " segundos");
        
        // Simulación de proceso de render
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(500);
                System.out.println("   Renderizando..." + (i + 1) * 33 + "%");
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        System.out.println("  Render completado exitosamente!");
    }
    
    public void mostrarConfiguracion() {
        System.out.println("  ️ Configuración de Render:");
        System.out.println("   Formato: " + formato);
        System.out.println("   Proyecto: " + proyecto.getNombre());
        System.out.println("   Calidad: Alta");
    }
    
    @Override
    public String toString() {
        return "Render{formato='" + formato + "', proyecto=" + proyecto.getNombre() + "}";
    }
}