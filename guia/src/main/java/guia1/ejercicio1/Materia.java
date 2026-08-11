package guia1.ejercicio1;

public class Materia {
    private int codigo;
    private String nombre;
    private double creditos;
    private boolean esObligatoria;

    public Materia(int codigo, String nombre, int creditos, boolean esObligatoria) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.esObligatoria = esObligatoria;
    }

    public double getCreditos() {
        return this.creditos;
    }
}
