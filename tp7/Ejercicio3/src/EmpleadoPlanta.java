// Subclase EmpleadoPlanta
public class EmpleadoPlanta extends Empleado {
    private double sueldoBase;
    private int anosAntiguedad;
    
    public EmpleadoPlanta(String nombre, String id, double sueldoBase, int anosAntiguedad) {
        super(nombre, id);
        this.sueldoBase = sueldoBase;
        this.anosAntiguedad = anosAntiguedad;
    }
    
    @Override
    public double calcularSueldo() {
        return sueldoBase + (anosAntiguedad * 1000); // Bono por antigüedad
    }
    
    public double getSueldoBase() {
        return sueldoBase;
    }
    
    public int getAnosAntiguedad() {
        return anosAntiguedad;
    }
}