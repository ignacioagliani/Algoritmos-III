package guia2.ejercicio3;

public class Docente implements IntegranteFiuba {
    private final String nombre;
    private final int dni;
    private final int legajo;

    public Docente(String nombre, int dni, int legajo) {
        this.nombre = nombre;
        this.dni = dni;
        this.legajo = legajo;
    }

    @Override
    public void verIntegrante() {
        System.out.printf("Nombre: %s; DNI: %d; Tipo Integrante: Docente; Padron/Legajo: %d\n", this.nombre, this.dni, this. legajo);
    }

    @Override
    public int getLegajo() {
        return this.legajo;
    }
}
