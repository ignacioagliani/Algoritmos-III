package guia1.ejercicio6;

public class Fecha {
    private final int dia;
    private final int mes;
    private final int anio;

    public Fecha(int mes, int dia, int anio) {
        this.mesInt = mes;
        this.dia = dia;
        this.anio = anio;
    }

    public Fecha(String mes, int dia, int anio) {
        this.mesStr = mes;
        this.dia = dia;
        this.anio = anio;
    }

    public Fecha(int dia, int anio) {
        this.dia = dia;
        this.anio = anio;
    }
}
