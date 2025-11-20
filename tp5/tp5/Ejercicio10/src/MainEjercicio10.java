public class MainEjercicio10 {
    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 10: CuentaBancaria - ClaveSeguridad - Titular ===");
        
        CuentaBancaria cuenta = new CuentaBancaria("1234567890123456789012", 50000.0, "clave123");
        Titular titular = new Titular("Daniel Costa", "40123456");
        
        titular.setCuenta(cuenta);
        
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("Cuenta: " + titular.getCuenta());
        System.out.println("Clave Seguridad: " + titular.getCuenta().getClaveSeguridad());
        
        // Operaciones bancarias
        cuenta.depositar(15000.0);
        System.out.println("Saldo después de depósito: " + cuenta.getSaldo());
        
        cuenta.retirar(20000.0);
        System.out.println("Saldo después de retiro: " + cuenta.getSaldo());
        
        // Verificar relación bidireccional
        System.out.println("Misma cuenta: " + (titular.getCuenta() == cuenta));
        System.out.println("Mismo titular: " + (cuenta.getTitular() == titular));
    }
}