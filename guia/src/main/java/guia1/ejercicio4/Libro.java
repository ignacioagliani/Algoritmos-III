package guia1.ejercicio4;

import java.time.LocalDate;
import java.util.List;

public class Libro {
    private final String isbn;
    private final String titulo;
    private final LocalDate fechaPublicacion;
    private final List<String> autores;
    private int stock;
    private Cliente prestadoA;
    private Biblioteca biblotecaPropietaria;
    private final String ERR_SIN_LIBROS = "Te quedaste sin libros, gordo!";

    public Libro(String isbn, String titulo, String fechaPublicacion, List<String> autores, int stock, Biblioteca biblioteca) {
        LocalDate fechaParseada = LocalDate.parse(fechaPublicacion); // Formato AAAA-MM-DD
        this.isbn = isbn;
        this.titulo = titulo;
        this.fechaPublicacion = fechaParseada;
        this.autores = autores;
        this.stock = stock;
        this.prestadoA = null;
        this.biblotecaPropietaria = biblioteca;
    }

    public String getIsbn() {
        return this.isbn;
    }

    public String getTitulo() {
        return this.titulo;
    }

    public LocalDate getFechaPublicacion() {
        return this.fechaPublicacion;
    }

    public List<String> getAutores() {
        return this.autores;
    }

    public int getStock() {
        return this.stock;
    }

    public void aumentarStock(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("Cantidad a aumetar invalida");
        }
        this.stock += cantidad;
    }

    public void disminuirStock() {
        if (this.stock == 0) {
            throw new IllegalArgumentException(ERR_SIN_LIBROS);
        }
        this.stock -= 1;
    }

    public Cliente getPrestadoA() {
        return this.prestadoA;
    }

    public void setPrestado(Cliente cliente) {
        this.prestadoA = cliente;
    }

    public Biblioteca obtenerBibliotecaPropietaria() {
        return this.biblotecaPropietaria;
    }
}
