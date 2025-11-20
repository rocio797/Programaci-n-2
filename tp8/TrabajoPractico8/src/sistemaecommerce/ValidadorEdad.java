package sistemaecommerce;

import sistemaecommerce.excepciones.EdadInvalidaException;

public class ValidadorEdad {
    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad + ". Debe estar entre 0 y 120.");
        }
    }
    
    public static void main(String[] args) {
        try {
            validarEdad(25);
            System.out.println("Edad válida: 25");
            
            validarEdad(150);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        try {
            validarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}