public class Reproductor {
    // DEPENDENCIA DE USO: usa Canción temporalmente como parámetro
    public void reproducir(Cancion cancion) {
        System.out.println(" Reproduciendo: '" + cancion.getTitulo() + 
                          "' de " + cancion.getArtista().getNombre());
        System.out.println("   Género: " + cancion.getArtista().getGenero());
    }
    
    // Otro método con dependencia de uso
    public void pausar(Cancion cancion) {
        System.out.println(" Pausando: '" + cancion.getTitulo() + "'");
    }
    
    // Método que muestra información sin almacenar la canción
    public void mostrarInfo(Cancion cancion) {
        System.out.println("️ Información de la canción:");
        System.out.println("   Título: " + cancion.getTitulo());
        System.out.println("   Artista: " + cancion.getArtista().getNombre());
    }
}