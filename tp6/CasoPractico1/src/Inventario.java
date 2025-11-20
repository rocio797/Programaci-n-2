import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Inventario {
    private ArrayList<Producto> productos;
    
    public Inventario() {
        this.productos = new ArrayList<>();
    }
    
    // Método para agregar producto (Composición 1:N)
    public void agregarProducto(Producto p) {
        if (p != null && !productos.contains(p)) {
            productos.add(p);
            System.out.println("Producto agregado: " + p.getNombre());
        }
    }
    
    // Método para listar todos los productos usando for-each
    public void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
            return;
        }
        
        System.out.println("=== LISTA DE PRODUCTOS ===");
        for (Producto producto : productos) {
            producto.mostrarInfo();
        }
    }
    
    // Búsqueda lineal por ID
    public Producto buscarProductoPorId(String id) {
        for (Producto producto : productos) {
            if (producto.getId().equals(id)) {
                return producto;
            }
        }
        return null;
    }
    
    // Eliminar producto por ID
    public boolean eliminarProducto(String id) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            productos.remove(producto);
            System.out.println("Producto eliminado: " + producto.getNombre());
            return true;
        }
        System.out.println("Producto con ID " + id + " no encontrado.");
        return false;
    }
    
    // Actualizar stock
    public boolean actualizarStock(String id, int nuevaCantidad) {
        Producto producto = buscarProductoPorId(id);
        if (producto != null) {
            producto.setCantidad(nuevaCantidad);
            System.out.println("Stock actualizado para " + producto.getNombre() + ": " + nuevaCantidad);
            return true;
        }
        return false;
    }
    
    // Filtrar por categoría usando for-each
    public List<Producto> filtrarPorCategoria(CategoriaProducto categoria) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto producto : productos) {
            if (producto.getCategoria() == categoria) {
                resultado.add(producto);
            }
        }
        return resultado;
    }
    
    // Obtener total de stock
    public int obtenerTotalStock() {
        int total = 0;
        for (Producto producto : productos) {
            total += producto.getCantidad();
        }
        return total;
    }
    
    // Obtener producto con mayor stock (algoritmo de búsqueda)
    public Producto obtenerProductoConMayorStock() {
        if (productos.isEmpty()) return null;
        
        Producto mayorStock = productos.get(0);
        for (Producto producto : productos) {
            if (producto.getCantidad() > mayorStock.getCantidad()) {
                mayorStock = producto;
            }
        }
        return mayorStock;
    }
    
    // Filtrar productos por rango de precios
    public List<Producto> filtrarProductosPorPrecio(double min, double max) {
        List<Producto> resultado = new ArrayList<>();
        for (Producto producto : productos) {
            if (producto.getPrecio() >= min && producto.getPrecio() <= max) {
                resultado.add(producto);
            }
        }
        return resultado;
    }
    
    // Mostrar categorías disponibles usando values() del enum
    public void mostrarCategoriasDisponibles() {
        System.out.println("=== CATEGORÍAS DISPONIBLES ===");
        for (CategoriaProducto categoria : CategoriaProducto.values()) {
            System.out.println(categoria.toString());
        }
    }
    
    // Getter encapsulado (devuelve lista inmutable)
    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }
}