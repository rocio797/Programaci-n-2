public class MainEjercicio11 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 11: Reproductor - Canción - Artista (Dependencia de Uso) ===");
        
        // Crear artista y canción
        Artista artista = new Artista("The Beatles", "Rock");
        Cancion cancion = new Cancion("Yesterday", artista);
        
        // Crear reproductor
        Reproductor reproductor = new Reproductor();
        
        // USAR dependencia de uso - la canción se pasa como parámetro
        reproductor.reproducir(cancion);        // Dependencia de uso
        reproductor.mostrarInfo(cancion);       // Dependencia de uso
        reproductor.pausar(cancion);            // Dependencia de uso
        
        System.out.println("\n Verificación de DEPENDENCIA DE USO:");
        System.out.println("Reproductor NO almacena la canción como atributo");
        System.out.println("Canción se usa temporalmente como parámetro");
        System.out.println("Bajo acoplamiento entre clases");
        
        // Probar con otra canción
        Artista artista2 = new Artista("Queen", "Rock");
        Cancion cancion2 = new Cancion("Bohemian Rhapsody", artista2);
        reproductor.reproducir(cancion2);
    }
}