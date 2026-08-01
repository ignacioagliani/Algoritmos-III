package guia1.ejercicio4;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private final String nombre;
    private List<Libro> librosPedidos;
    private final String LIBRO_NO_PEDIDO = "Qué libro querés devolver, ladri? Si ni siquiera lo pediste";

    public Cliente(String nombre) {
        this.nombre = nombre;
        this.librosPedidos = new ArrayList<>();
    }

    public void pedirLibro(Libro libro) {
        Biblioteca biblioteca = libro.obtenerBibliotecaPropietaria();
        biblioteca.prestarLibro(libro, this);
        this.librosPedidos.add(libro);
    }

    public void devolverLibro(Libro libro) {
        if (!librosPedidos.contains(libro)) {
            throw new IllegalArgumentException(LIBRO_NO_PEDIDO);
        }
        Biblioteca biblioteca = libro.obtenerBibliotecaPropietaria();
        biblioteca.devolverLibro(libro);
        this.librosPedidos.remove(libro);
    }

    public List<Libro> devolverLibrosPedidos() {
        return this.librosPedidos;
    }
}
