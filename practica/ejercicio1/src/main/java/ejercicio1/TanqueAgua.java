package ejercicio1;

public class TanqueAgua {

    private final int maxCapacidad;
    private int ocupado = 0;

    public TanqueAgua(int c) {
        this.maxCapacidad = c;
    }

    public void agregarAgua(int a) {
        if (a + this.ocupado > this.maxCapacidad) {
            throw new IllegalArgumentException("ValueError: No hay espacio suficiente para esa cantidad de agua.");
        } else {
            ocupado += a;
        }
    }

    public void sacarAgua(int a) {
        if (this.ocupado - a < 0) {
            throw new IllegalArgumentException("ValueError: No hay suficiente agua para retirar esa cantidad.");
        } else {
            this.ocupado -= a;
        }
    }

    public void cantidadAgua() {
        System.out.println(this.ocupado);
    }

    @Override public String toString() {
        return "Tanque con " + this.ocupado + "/" + this.maxCapacidad + " litros de agua";
    }
}
