package guia1.ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Cliente yo = new Cliente("Ignacio Agliani");

        Biblioteca bibliotecaEjemplo = new Biblioteca();

        List<String> autores = new ArrayList<>();
        autores.add("Autor1");
        autores.add("Autor2");

        List<String> kiyo = new ArrayList<>();
        kiyo.add("Robert T. Kiyosaki");
        Libro biblia = new Libro("9781644730997","Biblia", "1455-01-01", autores, 10, bibliotecaEjemplo);
        Libro prpp = new Libro("9788466373005", "Padre Rico Padre Pobre", "1997-04-08", kiyo, 5, bibliotecaEjemplo);

        bibliotecaEjemplo.agregarLibro(biblia);
        System.out.println(bibliotecaEjemplo.consultarPrestados(yo));
        System.out.println(bibliotecaEjemplo.consultarStockFecha("2222-02-22"));
        System.out.println(bibliotecaEjemplo.consultarStockFecha("1455-01-01"));

    }
}
