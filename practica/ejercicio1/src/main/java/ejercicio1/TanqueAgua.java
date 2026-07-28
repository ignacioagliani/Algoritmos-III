package ejercicio1;

public class TanqueAgua {

    private final int maxCapacidad;
    private int ocupado = 0;

    public TanqueAgua(int capacidad) {
        this.maxCapacidad = capacidad;
    }

    public void agregarAgua(int cantidadAgregar) {
        if (cantidadAgregar + this.ocupado > this.maxCapacidad) {
            throw new IllegalArgumentException("No hay espacio suficiente para esa cantidad de agua.");
        }
        ocupado += cantidadAgregar;
    }

    public void sacarAgua(int litrosSacar) {
        if (this.ocupado - litrosSacar < 0) {
            throw new IllegalArgumentException("No hay suficiente agua para retirar esa cantidad.");
        }
        this.ocupado -= litrosSacar;
    }

    public int cantidadAgua() {
        return this.ocupado;
    }

    @Override
    public String toString() {
        return "Tanque con " + this.ocupado + "/" + this.maxCapacidad + " litros de agua";
    }
}
