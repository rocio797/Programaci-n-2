public class Empleado {
    // Atributos privados (encapsulamiento)
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    
    // Atributo estático compartido por todas las instancias
    private static int totalEmpleados = 0;
    
    // Constructor 1: Recibe todos los atributos como parámetros
    public Empleado(int id, String nombre, String puesto, double salario) {
        // Uso de 'this' para diferenciar atributos de parámetros
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        
        // Incrementar contador estático
        totalEmpleados++;
    }
    
    // Constructor 2: Recibe solo nombre y puesto (sobrecarga de constructores)
    public Empleado(String nombre, String puesto) {
        // Uso de 'this' para llamar a otro constructor
        this(totalEmpleados + 1, nombre, puesto, 1000.0); // Salario por defecto
    }
    
    // Métodos Getter y Setter (encapsulamiento)
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getPuesto() {
        return puesto;
    }
    
    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
    
    public double getSalario() {
        return salario;
    }
    
    public void setSalario(double salario) {
        this.salario = salario;
    }
    
    // Métodos sobrecargados actualizarSalario
    // Versión 1: Recibe porcentaje de aumento
    public void actualizarSalario(double porcentaje) {
        if (porcentaje > 0) {
            double aumento = this.salario * (porcentaje / 100);
            this.salario += aumento;
        }
    }
    
    // Versión 2: Recibe cantidad fija a aumentar (sobrecarga de métodos)
    public void actualizarSalario(int cantidadFija) {
        if (cantidadFija > 0) {
            this.salario += cantidadFija;
        }
    }
    
    // Método toString() para representación legible del objeto
    @Override
    public String toString() {
        return String.format("Empleado [ID: %d, Nombre: %s, Puesto: %s, Salario: $%.2f]", 
                           id, nombre, puesto, salario);
    }
    
    // Método estático para obtener el total de empleados
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
}