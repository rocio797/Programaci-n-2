import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Crear inventario
        Inventario inventario = new Inventario();
        
        // 1. Crear al menos cinco productos con diferentes categorías
        System.out.println("=== CREANDO PRODUCTOS ===");
        Producto p1 = new Producto("P001", "Laptop", 2500.0, 10, CategoriaProducto.ELECTRONICA);
        Producto p2 = new Producto("P002", "Manzanas", 5.0, 100, CategoriaProducto.ALIMENTOS);
        Producto p3 = new Producto("P003", "Camisa", 45.0, 50, CategoriaProducto.ROPA);
        Producto p4 = new Producto("P004", "Silla", 120.0, 30, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("P005", "Smartphone", 1800.0, 25, CategoriaProducto.ELECTRONICA);
        
        // Agregar productos al inventario
        inventario.agregarProducto(p1);
        inventario.agregarProducto(p2);
        inventario.agregarProducto(p3);
        inventario.agregarProducto(p4);
        inventario.agregarProducto(p5);
        
        System.out.println("\n");
        
        // 2. Listar todos los productos
        System.out.println("=== LISTADO COMPLETO DE PRODUCTOS ===");
        inventario.listarProductos();
        
        // 3. Buscar producto por ID
        System.out.println("=== BÚSQUEDA POR ID ===");
        Producto encontrado = inventario.buscarProductoPorId("P003");
        if (encontrado != null) {
            System.out.println("Producto encontrado:");
            encontrado.mostrarInfo();
        }
        
        // 4. Filtrar productos por categoría específica
        System.out.println("=== FILTRADO POR ELECTRÓNICA ===");
        List<Producto> electronicos = inventario.filtrarPorCategoria(CategoriaProducto.ELECTRONICA);
        for (Producto producto : electronicos) {
            producto.mostrarInfo();
        }
        
        // 5. Eliminar producto por ID
        System.out.println("=== ELIMINACIÓN DE PRODUCTO ===");
        inventario.eliminarProducto("P002");
        System.out.println("Lista después de eliminar:");
        inventario.listarProductos();
        
        // 6. Actualizar stock
        System.out.println("=== ACTUALIZACIÓN DE STOCK ===");
        inventario.actualizarStock("P001", 15);
        
        // 7. Mostrar total de stock
        System.out.println("=== TOTAL DE STOCK ===");
        System.out.println("Total de productos en stock: " + inventario.obtenerTotalStock());
        
        // 8. Obtener producto con mayor stock
        System.out.println("=== PRODUCTO CON MAYOR STOCK ===");
        Producto mayorStock = inventario.obtenerProductoConMayorStock();
        if (mayorStock != null) {
            mayorStock.mostrarInfo();
        }
        
        // 9. Filtrar productos por precio ($1000 - $3000)
        System.out.println("=== PRODUCTOS ENTRE $1000 Y $3000 ===");
        List<Producto> porPrecio = inventario.filtrarProductosPorPrecio(1000, 3000);
        for (Producto producto : porPrecio) {
            producto.mostrarInfo();
        }
        
        // 10. Mostrar categorías disponibles
        System.out.println("=== CATEGORÍAS DISPONIBLES ===");
        inventario.mostrarCategoriasDisponibles();
    }
}