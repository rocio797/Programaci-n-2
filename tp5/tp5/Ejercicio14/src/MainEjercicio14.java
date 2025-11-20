public class MainEjercicio14 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 14: EditorVideo - Proyecto - Render (Dependencia de Creación) ===");
        
        // Crear proyectos
        Proyecto proyecto1 = new Proyecto("Documental Naturaleza", 120);
        Proyecto proyecto2 = new Proyecto("Cortometraje Animación", 45);
        Proyecto proyecto3 = new Proyecto("Video Musical", 5);
        
        // Crear editor de video
        EditorVideo editor = new EditorVideo();
        
        // USAR dependencia de creación - el editor CREA Render internamente
        System.out.println("--- Exportación simple ---");
        editor.exportar("MP4_1080p", proyecto1);
        
        System.out.println("\n--- Exportación múltiples formatos ---");
        editor.exportarMultiplesFormatos(proyecto2, "MP4_720p", "AVI", "MOV");
        
        System.out.println("\n--- Previsualización ---");
        editor.previsualizar(proyecto3);
        
        System.out.println("\n--- Procesamiento por lote ---");
        Proyecto[] loteProyectos = {proyecto1, proyecto2, proyecto3};
        editor.procesarLote(loteProyectos, "MP4_1080p");
        
        System.out.println("\n  Verificación de DEPENDENCIA DE CREACIÓN:");
        System.out.println(" EditorVideo CREA Render internamente con 'new'");
        System.out.println(" Render NO se almacena como atributo permanente");
        System.out.println(" Cada render existe solo durante la ejecución del método");
        System.out.println(" EditorVideo controla completamente la creación de Render");
        System.out.println(" Puede crear múltiples instancias temporales de Render");
        
        // Demostración adicional
        System.out.println("\n  Demostración: Los proyectos existen independientemente");
        proyecto1.mostrarInfo();
        proyecto2.mostrarInfo();
        proyecto3.mostrarInfo();
    }
}