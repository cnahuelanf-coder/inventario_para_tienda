
import clases.ComputadoraPortatil;
import clases.ProductoElectrodomestico;
import clases.Televisor;
import clases.TiendaElectronica;

public class Aplicacion {
    public static void main(String[] args) {
        
        TiendaElectronica tienda = new TiendaElectronica();
    
        Televisor tv1 = new Televisor("Smart TV Samsung", 599.99, 10, 55, "4K UHD");
        Televisor tv2 = new Televisor("Smart TV LG", 749.99, 5, 65, "4K OLED");
        Televisor tv3 = new Televisor("TV Sony", 899.99, 3, 75, "8K HDR");
        
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(tv3);
        
        ComputadoraPortatil laptop1 = new ComputadoraPortatil(
            "Laptop Dell XPS", 1299.99, 8, "Dell", 16, "DL2024-001"
        );
        ComputadoraPortatil laptop2 = new ComputadoraPortatil(
            "Laptop HP Pavilion", 899.99, 12, "HP", 8, "HP2024-002"
        );
        ComputadoraPortatil laptop3 = new ComputadoraPortatil(
            "MacBook Pro", 2499.99, 0, "Apple", 32, "AP2024-003"
        );
        
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);
        tienda.agregarProducto(laptop3);
        
        tienda.mostrarTodosLosProductos();
        
        tienda.realizarVenta("Smart TV Samsung", 3);
        System.out.println();
        
        tienda.realizarVenta("Laptop Dell XPS", 2);
        System.out.println();
        
        tienda.realizarVenta("Smart TV LG", 5);
        System.out.println();
        
        tienda.realizarVenta("MacBook Pro", 1);
        System.out.println();
        
        tienda.realizarVenta("TV Sony", 5);
        System.out.println();
        
        tienda.realizarVenta("Tablet Samsung", 1);
        System.out.println();
        
        tienda.mostrarTodosLosProductos();
        
        System.out.println("   BÚSQUEDA DE PRODUCTO");
        ProductoElectrodomestico productoEncontrado = 
            tienda.buscarProductoPorNombre("Laptop HP Pavilion");
        
        if (productoEncontrado != null) {
            System.out.println("Producto encontrado:");
            System.out.println(productoEncontrado.mostrarInformacion());
        } else {
            System.out.println("Producto no encontrado.");
        }
    }
}

