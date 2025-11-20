public class MainEjercicio9 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 9: CitaMédica - Paciente - Profesional ===");
        
        Paciente paciente = new Paciente("Sofía González", "OSDE");
        Profesional profesional = new Profesional("Dr. Martín López", "Cardiología");
        CitaMedica cita = new CitaMedica("2024-03-20", "10:00", paciente, profesional);
        
        System.out.println("Cita Médica: " + cita);
        System.out.println("Paciente: " + cita.getPaciente());
        System.out.println("Profesional: " + cita.getProfesional());
        
        // Tanto paciente como profesional existen independientemente
        System.out.println("Paciente independiente: " + paciente);
        System.out.println("Profesional independiente: " + profesional);
    }
}