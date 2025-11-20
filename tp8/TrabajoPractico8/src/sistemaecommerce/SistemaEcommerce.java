package sistemaecommerce;

import sistemaecommerce.modelos.*;
import sistemaecommerce.interfaces.*;
import sistemaecommerce.excepciones.EdadInvalidaException;

public class SistemaEcommerce {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA E-COMMERCE ===");
        System.out.println("Demostración de Interfaces y Excepciones\n");
        
        // =============================================
        // PARTE 1: DEMOSTRACIÓN DE INTERFACES
        // =============================================
        
        System.out.println("--- PARTE 1: SISTEMA E-COMMERCE CON INTERFACES ---");
        
        // 1. Crear cliente
        Cliente cliente = new Cliente("Juan Pérez", "juan@email.com");
        System.out.println("Cliente creado: " + cliente.getNombre());
        
        // 2. Crear productos
        Producto producto1 = new Producto("Laptop Gaming", 1500.0);
        Producto producto2 = new Producto("Mouse Inalámbrico", 25.0);
        Producto producto3 = new Producto("Teclado Mecánico", 75.0);
        
        System.out.println("\nProductos creados:");
        System.out.println("- " + producto1.getNombre() + ": $" + producto1.getPrecio());
        System.out.println("- " + producto2.getNombre() + ": $" + producto2.getPrecio());
        System.out.println("- " + producto3.getNombre() + ": $" + producto3.getPrecio());
        
        // 3. Crear pedido y agregar productos
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(producto1);
        pedido.agregarProducto(producto2);
        pedido.agregarProducto(producto3);
        
        // 4. Calcular total usando la interfaz Pagable
        System.out.println("\n--- Cálculo de totales ---");
        System.out.println("Total del pedido: $" + pedido.calcularTotal());
        
        // 5. Demostrar polimorfismo con Pagable
        System.out.println("\n--- Polimorfismo con interfaz Pagable ---");
        Pagable[] elementosPagables = {producto1, producto2, producto3, pedido};
        
        for (Pagable elemento : elementosPagables) {
            if (elemento instanceof Producto) {
                Producto p = (Producto) elemento;
                System.out.println("Producto " + p.getNombre() + ": $" + elemento.calcularTotal());
            } else if (elemento instanceof Pedido) {
                System.out.println("Pedido completo: $" + elemento.calcularTotal());
            }
        }
        
        // 6. Cambiar estados del pedido (demostrar interfaz Notificable)
        System.out.println("\n--- Notificaciones de estado ---");
        pedido.cambiarEstado("PROCESANDO");
        pedido.cambiarEstado("ENVIADO");
        pedido.cambiarEstado("ENTREGADO");
        
        // 7. Procesar pagos con diferentes métodos
        System.out.println("\n--- Procesamiento de pagos ---");
        
        // Pago con Tarjeta de Crédito (con descuento)
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456", "Juan Pérez");
        double total = pedido.calcularTotal();
        double totalConDescuento = tarjeta.aplicarDescuento(total);
        
        System.out.println("Total original: $" + total);
        System.out.println("Total con 5% de descuento: $" + totalConDescuento);
        tarjeta.procesarPago(totalConDescuento);
        
        // Pago con PayPal (sin descuento)
        PayPal paypal = new PayPal("juan@email.com");
        paypal.procesarPago(total);
        
        // =============================================
        // PARTE 2: DEMOSTRACIÓN DE EXCEPCIONES
        // =============================================
        
        System.out.println("\n\n--- PARTE 2: MANEJO DE EXCEPCIONES ---");
        
        // 1. Demostrar ArithmeticException
        System.out.println("\n1. División segura:");
        try {
            double resultado = dividir(10, 2);
            System.out.println("10 / 2 = " + resultado);
            
            resultado = dividir(10, 0); // Esto lanzará excepción
            System.out.println("10 / 0 = " + resultado);
            
        } catch (ArithmeticException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        
        // 2. Demostrar NumberFormatException
        System.out.println("\n2. Conversión de cadena a número:");
        try {
            String textoValido = "123";
            int numero = Integer.parseInt(textoValido);
            System.out.println("Texto '" + textoValido + "' convertido a: " + numero);
            
            String textoInvalido = "abc";
            int numeroInvalido = Integer.parseInt(textoInvalido); // Esto lanzará excepción
            System.out.println("Texto '" + textoInvalido + "' convertido a: " + numeroInvalido);
            
        } catch (NumberFormatException e) {
            System.out.println("Error capturado: No se puede convertir texto a número");
        }
        
        // 3. Demostrar excepción personalizada
        System.out.println("\n3. Validación de edad con excepción personalizada:");
        try {
            validarEdad(25);
            System.out.println("Edad 25: Válida");
            
            validarEdad(150); // Esto lanzará excepción
            System.out.println("Edad 150: Válida");
            
        } catch (EdadInvalidaException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        
        try {
            validarEdad(-5); // Esto lanzará excepción
            System.out.println("Edad -5: Válida");
            
        } catch (EdadInvalidaException e) {
            System.out.println("Error capturado: " + e.getMessage());
        }
        
        // 4. Demostrar try-with-resources
        System.out.println("\n4. Lectura de archivo con try-with-resources:");
        leerArchivo("archivo.txt");
        
        // =============================================
        // CONCLUSIÓN
        // =============================================
        
        System.out.println("\n\n=== CONCLUSIÓN ===");
        System.out.println("Interfaces implementadas: Pagable, Pago, PagoConDescuento, Notificable");
        System.out.println("Herencia múltiple demostrada: TarjetaCredito implementa PagoConDescuento");
        System.out.println("Polimorfismo aplicado con interfaz Pagable");
        System.out.println("Excepciones manejadas: ArithmeticException, NumberFormatException");
        System.out.println("Excepción personalizada creada: EdadInvalidaException");
        System.out.println("Try-with-resources implementado correctamente");
        System.out.println("\n¡Trabajo Práctico 8 completado exitosamente!");
    }
    
    // Método para demostrar ArithmeticException
    public static double dividir(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir por cero");
        }
        return a / b;
    }
    
    // Método para demostrar excepción personalizada
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad + ". Debe estar entre 0 y 120.");
        }
    }
    
    // Método para demostrar try-with-resources
    public static void leerArchivo(String nombreArchivo) {
        try (java.io.BufferedReader br = new java.io.BufferedReader(new java.io.FileReader(nombreArchivo))) {
            String linea;
            System.out.println("Contenido del archivo '" + nombreArchivo + "':");
            while ((linea = br.readLine()) != null) {
                System.out.println("   " + linea);
            }
        } catch (java.io.FileNotFoundException e) {
            System.out.println("️Archivo no encontrado: " + nombreArchivo + " (esto es esperado para la demostración)");
        } catch (java.io.IOException e) {
            System.out.println("Error de lectura: " + e.getMessage());
        }
    }
}