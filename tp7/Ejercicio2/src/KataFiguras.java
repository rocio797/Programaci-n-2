// Clase principal para prueba
public class KataFiguras {
    public static void main(String[] args) {
        // Array polimórfico de Figuras
        Figura[] figuras = {
            new Circulo("Círculo A", 5.0),
            new Rectangulo("Rectángulo B", 4.0, 6.0),
            new Circulo("Círculo C", 3.5),
            new Rectangulo("Rectángulo D", 8.0, 3.0)
        };
        
        // Polimorfismo - cada figura calcula su área específica
        System.out.println("=== CÁLCULO DE ÁREAS ===");
        for (Figura figura : figuras) {
            figura.mostrarNombre();
            System.out.println("Área: " + String.format("%.2f", figura.calcularArea()));
            System.out.println("--------------------");
        }
        
        // Cálculo del área total
        double areaTotal = 0;
        for (Figura figura : figuras) {
            areaTotal += figura.calcularArea();
        }
        System.out.println("Área total de todas las figuras: " + String.format("%.2f", areaTotal));
    }
}