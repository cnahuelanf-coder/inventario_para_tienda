package clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
    private String marca;
    private int memoriaRAM;
    private String numeroSerie;

public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRAM, String numeroSerie) {
        super(nombre, precio, cantidadDisponible);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

public ComputadoraPortatil(String nombre, double precio, String marca, int memoriaRAM, String numeroSerie) {
        super(nombre, precio);
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
    }

@Override
public String toString() {
    return "ComputadoraPortatil [marca=" + marca + ", memoriaRAM=" + memoriaRAM + ", numeroSerie=" + numeroSerie + "]";
}

    


}
