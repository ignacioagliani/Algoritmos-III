package guia1.ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private List<Carrera> carrerasCursando;
    private List<Materia> materiasAprobadas;
    private int legajo;

    private final static String CARRERA_NO_REGISTRADA = "No dado de alta en esa carrera";
    private final static String CARRERA_EN_CURSO = "Ya estas cursando esa carrera papu";
    private final static String MATERIA_YA_APROBADA = "Ya aprobaste esta materia";

    public Usuario(int legajo) {
        this.carrerasCursando = new ArrayList<>();
        this.materiasAprobadas = new ArrayList<>();
        this.legajo = legajo;
    }

    public void inscribirCarrera(Carrera carrera) {
        if (this.carrerasCursando.contains(carrera)) {
            throw new IllegalArgumentException(CARRERA_EN_CURSO);
        }
        this.carrerasCursando.add(carrera);
    }

    public void marcarAprobada(Materia materia) {
        if (this.materiasAprobadas.contains(materia)) {
            throw new IllegalArgumentException(MATERIA_YA_APROBADA);
        }
        this.materiasAprobadas.add(materia);
    }

    public double consultarEstadoCarrera(Carrera carrera) {
        if (!this.carrerasCursando.contains(carrera)) {
            throw new IllegalArgumentException(CARRERA_NO_REGISTRADA);
        }
        return carrera.devolverEstado(this.materiasAprobadas);
    }
}
