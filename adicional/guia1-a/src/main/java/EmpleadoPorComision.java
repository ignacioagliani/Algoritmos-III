public class EmpleadoPorComision extends Empleado {
    private final double ventas;
    private final double porcentajeComision;

    public EmpleadoPorComision(String name, double salary, double ventas, double pctCom) {
        super(name, salary);
        this.ventas = ventas;
        this.porcentajeComision = pctCom;
    }

    @Override
    public double calcularSueldo() {
        return this.sueldoBase + (this.ventas * this.porcentajeComision);
    }
}
