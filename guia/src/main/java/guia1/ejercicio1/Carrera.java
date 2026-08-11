package guia1.ejercicio1;

import java.util.List;

public class Carrera {
    private List<Materia> materiasObligatorias;
    private List<Materia> materiasNoObligatorias;
    private double minCreditos;
    private String nombre;
    private final static String FALTA_APROBAR_MATERIAS = "Hay materias que faltan aprobar";

    public Carrera(String nombre, double minCreditos, List<Materia> materiasObligatorias, List<Materia> materiasNoObligatorias) {
        this.nombre = nombre;
        this.minCreditos = minCreditos;
        this.materiasObligatorias = materiasObligatorias;
        this.materiasNoObligatorias = materiasNoObligatorias;
    }

    public double devolverEstado(List<Materia> materiasAprobadas) {
        // Devuelve porcentaje de avance
        double creditosAlumno = 0;
        int obligatoriasAprobadas = 0;
        for (Materia materia : materiasAprobadas) {
            if (this.materiasObligatorias.contains(materia) || this.materiasNoObligatorias.contains(materia)) {
                creditosAlumno += materia.getCreditos();
                obligatoriasAprobadas = (this.materiasObligatorias.contains(materia)) ? obligatoriasAprobadas + 1 : obligatoriasAprobadas;
            }
        }
        return (creditosAlumno / this.minCreditos * 100);
    }
}
