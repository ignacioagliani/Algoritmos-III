package guia2.ejercicio3;

public class Alumno implements IntegranteFiuba {
    private final String nombre;
    private final int dni;
    private final int legajo;

    public Alumno(String nombre, int dni, int padron) {
        this.nombre = nombre;
        this.dni = dni;
        this.legajo = padron;
    }

    @Override
    public void verIntegrante() {
        System.out.printf("Nombre: %s; DNI: %d; Tipo Integrante: Alumno; Padron/Legajo: %d\n", this.nombre, this.dni, this. legajo);
    }

    @Override
    public int getLegajo() {
        return this.legajo;
    }
}
