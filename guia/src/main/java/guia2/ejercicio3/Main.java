package guia2.ejercicio3;

public class Main {
    public static void main(String[] args) {
        Fiuba fiuba = new Fiuba();
        fiuba.cargarIntegrante("Ignacio Aglini", 1234567, 111111, 0);
        fiuba.cargarIntegrante("Moche", 1234566, 111110, 0);
        fiuba.cargarIntegrante("Monti", 1234568, 111112, 0);
        fiuba.cargarIntegrante("Palo", 1234560, 111117, 0);

        fiuba.cargarIntegrante("Martin Buchwld", 111111, 1234, 1);
        fiuba.cargarIntegrante("Diego Essaya", 22222, 111110, 1);
        fiuba.cargarIntegrante("Maria Eugenia Di Iorio y Lucero", 1234511, 101111, 1);
        fiuba.cargarIntegrante("Ezequiel Genender", 444444, 11111, 1);

        System.out.println("ALUMNOS:");
        fiuba.listarAlumnos();

        System.out.println("DOCENTES:");
        fiuba.listarDocentes();
    }
}
