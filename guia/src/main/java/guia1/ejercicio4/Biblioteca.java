package guia1.ejercicio4;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;

public class Biblioteca {
    private HashMap<String, Libro> librosIsbn;
    private final String ERR_LIBRO_NO_ESTA = "Libro no está en BD";

    public Biblioteca() {
        this.librosIsbn = new HashMap<>();
    }

    public void agregarLibro(Libro libro) {
        if (!librosIsbn.containsKey(libro.getIsbn())) {
            this.librosIsbn.put(libro.getIsbn(), libro);
        } else {
            Libro libroGuardado = this.librosIsbn.get(libro.getIsbn());
            libroGuardado.aumentarStock(libro.getStock());
        }
    }

    public void quitarLibro(Libro libro) {
        if (!librosIsbn.containsKey(libro.getIsbn()) || libro.getStock() == 0) {
            throw new IllegalArgumentException(ERR_LIBRO_NO_ESTA);
        }
        libro.disminuirStock();
        if (libro.getStock() == 0) {
            this.librosIsbn.remove(libro.getIsbn());
        }
    }

    public int consultarStockTitulo(String titulo) {
        int stock = 0;

        for (Libro book : this.librosIsbn.values()) {
            if (book.getTitulo().equals(titulo)) {
                stock += book.getStock();
            }
        }

        return stock;
    }

    public int consultarStockFecha(String fecha) {
        LocalDate fechaParseada = LocalDate.parse(fecha);
        int stock = 0;

        for (Libro book : this.librosIsbn.values()) {
            if (book.getFechaPublicacion().equals(fechaParseada)) {
                stock += book.getStock();
            }
        }

        return stock;
    }

    public int consultarStockAutor(String autor) {
        int stock = 0;

        for (Libro book : this.librosIsbn.values()) {
            for (String aut : book.getAutores()) {
                if (aut.equals(autor)) {
                    stock += book.getStock();
                }
            }
        }

        return stock;
    }

    public void prestarLibro(Libro libro, Cliente cliente) {
        if (libro.getStock() == 0) {
            throw new IllegalArgumentException(ERR_LIBRO_NO_ESTA);
        }
        libro.disminuirStock();
        libro.setPrestado(cliente);
    }

    public void devolverLibro(Libro libro) {
        libro.setPrestado(null);
        libro.aumentarStock(1);
    }

    public List<Libro> consultarPrestados(Cliente cliente) {
        return cliente.devolverLibrosPedidos();
    }
}
