package clases;

public class Televisor extends ProductoElectrodomestico {
    private int tamanoPantalla;
    private String resolucion;

public Televisor(String nombre, double precio, int cantidadDisponible, int tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

public Televisor(String nombre, double precio, int tamanoPantalla, String resolucion) {
        super(nombre, precio);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

@Override
public String toString() {
    return "Televisor [Tamaño Pantalla=" + tamanoPantalla + ", resolución=" + resolucion + "]";
}

    

}
