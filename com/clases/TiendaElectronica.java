package clases;
import java.util.ArrayList;

public class TiendaElectronica {
    private ArrayList<ProductoElectrodomestico> listaDeProductos;
    
    public TiendaElectronica() {
        listaDeProductos = new ArrayList<>();
    }

    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto agregado: " + producto.getNombre());
    }
    
    public void mostrarTodosLosProductos() {
        System.out.println("   INVENTARIO DE PRODUCTOS");
        
        if (listaDeProductos.isEmpty()) {
            System.out.println("No hay productos en el inventario.");
        } else {
            for (ProductoElectrodomestico producto : listaDeProductos) {
                System.out.println(producto.mostrarInformacion());
            }
        }
    }
    
    public ProductoElectrodomestico buscarProductoPorNombre(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }
    
    public void realizarVenta(String nombreProducto, int cantidad) {
        ProductoElectrodomestico producto = buscarProductoPorNombre(nombreProducto);
        
        if (producto == null) {
            System.out.println("Producto no encontrado: " + nombreProducto);
            return;
        }
        if (producto.getCantidadDisponible() == 0) {
            System.out.println("Producto agotado: " + nombreProducto);
            return;
        }
        if (producto.getCantidadDisponible() >= cantidad) {
            producto.setCantidadDisponible(producto.getCantidadDisponible() - cantidad);
            System.out.println("Venta realizada: " + cantidad + " unidad(es) de " + nombreProducto);
            System.out.println("Cantidad restante: " + producto.getCantidadDisponible());
        } else {
            System.out.println("Stock insuficiente. Disponible: " + producto.getCantidadDisponible());
        }
    }

}
