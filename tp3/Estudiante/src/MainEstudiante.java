
public class MainEstudiante {
    public static void main(String[] args) {
        Estudiante estudiante1 = new Estudiante("David", "Torres", "Programación II", 6.5);
        
        estudiante1.mostrarInfo();
        estudiante1.subirCalificacion(1.5);
        estudiante1.bajarCalificacion(0.5);
        estudiante1.mostrarInfo();
    }
}