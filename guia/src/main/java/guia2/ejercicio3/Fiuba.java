package guia2.ejercicio3;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class Fiuba {
    private enum TipoIntegrante {ALUMNO, DOCENTE};
    private Map<Integer, IntegranteFiuba> alumnos;
    private Map<Integer, IntegranteFiuba> docentes;
    private final static String ERR_EXISTE_LEGAJO = "Integrante ya registrado";
    private final static String ERR_DNI_CARGADO = "DNI ya registrado";
    private final static String ERR_TIPO_INVALIDO = "¿Qué pusiste flaco? Es 0 para alumnos y 1 para docentes";

    public Fiuba() {
        this.alumnos = new HashMap<>();
        this.docentes = new HashMap<>();
    }

    public void cargarIntegrante(String nombre, int dni, int legajo, int tipo) {
        // 0 alumno, 1 docente.
        if (alumnos.containsKey(dni) || docentes.containsKey(dni)) {
            throw new IllegalArgumentException(ERR_DNI_CARGADO);
        }
        if (tipo < 0 || tipo >= TipoIntegrante.values().length) {
            throw new IllegalArgumentException(ERR_TIPO_INVALIDO);
        }
        TipoIntegrante t = TipoIntegrante.values()[tipo];
        switch (t) {
            case ALUMNO:
                if (!existeLegajo(legajo, this.alumnos.values())) {
                    this.alumnos.put(dni, new Alumno(nombre, dni, legajo));
                } else {
                    throw new IllegalArgumentException(ERR_EXISTE_LEGAJO);
                }
                break;
            case DOCENTE:
                if (!existeLegajo(legajo, this.docentes.values())) {
                    this.docentes.put(dni, new Docente(nombre, dni, legajo));
                } else {
                    throw new IllegalArgumentException(ERR_EXISTE_LEGAJO);
                }
                break;
        }
    }

    public void listarAlumnos() {
        for (IntegranteFiuba alum : this.alumnos.values()) {
            alum.verIntegrante();
        }
    }

    public void listarDocentes() {
        for (IntegranteFiuba doc : this.docentes.values()) {
            doc.verIntegrante();
        }
    }

    private boolean existeLegajo(int legajo, Collection<IntegranteFiuba> integrantes) {
        for (IntegranteFiuba i : integrantes) {
            if (i.getLegajo() == legajo) {return true;}
        }
        return false;
    }
}
