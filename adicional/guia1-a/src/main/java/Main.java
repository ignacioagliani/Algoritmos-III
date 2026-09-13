import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Empleado> listaMulas = new ArrayList<>();
        Empleado nacho = new EmpleadoFijo("Nacho", 100000);
        Empleado rafa = new EmpleadoFijo("Rafitaa", 1000000);
        Empleado moche = new EmpleadoPorComision("Moche", 100000,25000,11);

        listaMulas.add(nacho);
        listaMulas.add(rafa);
        listaMulas.add(moche);

        for (Empleado e : listaMulas) {
            e.mostrarRecibo();
        }
    }
}
