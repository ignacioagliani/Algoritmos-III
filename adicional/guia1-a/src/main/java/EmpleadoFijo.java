public class EmpleadoFijo extends Empleado {

    public EmpleadoFijo(String name, double salary) {
        super(name, salary);
    }

    @Override
    public double calcularSueldo() {
        return this.sueldoBase;
    }
}
