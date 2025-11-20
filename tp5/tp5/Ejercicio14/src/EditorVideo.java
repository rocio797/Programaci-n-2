public class EditorVideo {
    // DEPENDENCIA DE CREACIÓN: crea Render internamente
    
    public void exportar(String formato, Proyecto proyecto) {
        // CREA el Render internamente - DEPENDENCIA DE CREACIÓN
        Render render = new Render(formato, proyecto);
        
        System.out.println("  Iniciando exportación...");
        render.mostrarConfiguracion();
        render.ejecutarRender();
        
        // El objeto render NO se almacena como atributo de la clase
    }
    
    public void exportarMultiplesFormatos(Proyecto proyecto, String... formatos) {
        System.out.println("  Exportando proyecto '" + proyecto.getNombre() + "' en múltiples formatos:");
        
        for (String formato : formatos) {
            // CREA un Render para cada formato
            Render render = new Render(formato, proyecto);
            System.out.println(" ️ Exportando en formato: " + formato);
            render.ejecutarRender();
        }
        
        System.out.println("  Exportación múltiple completada");
    }
    
    public void previsualizar(Proyecto proyecto) {
        // CREA un Render temporal para previsualización
        Render renderPreview = new Render("PREVIEW_LOW", proyecto);
        
        System.out.println(" ️ Generando previsualización...");
        renderPreview.mostrarConfiguracion();
        System.out.println("  [Mostrando previsualización del proyecto]");
    }
    
    public void procesarLote(Proyecto[] proyectos, String formato) {
        System.out.println("  Procesando lote de " + proyectos.length + " proyectos...");
        
        for (int i = 0; i < proyectos.length; i++) {
            // CREA un Render para cada proyecto en el lote
            Render render = new Render(formato, proyectos[i]);
            System.out.println("\n   Proyecto " + (i + 1) + ": " + proyectos[i].getNombre());
            render.ejecutarRender();
        }
        
        System.out.println("  Procesamiento de lote completado");
    }
}