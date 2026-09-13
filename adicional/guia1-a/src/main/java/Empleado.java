public abstract class Empleado {
    protected final String nombre;
    protected final double sueldoBase;

    public Empleado(String name, double salary) {
        this.nombre = name;
        this.sueldoBase = salary;
    }

    public abstract double calcularSueldo();

    public void mostrarRecibo() {
        System.out.printf("Nombre: %s | Sueldo: %f\n", this.nombre, this.calcularSueldo());
    }
}
