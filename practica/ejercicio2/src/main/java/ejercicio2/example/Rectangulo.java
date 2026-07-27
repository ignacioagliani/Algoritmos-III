package ejercicio2.example;

public class Rectangulo {
    private final int alto;
    private final int ancho;

    public Rectangulo(int h, int w) {
        this.alto = h;
        this.ancho = w;
    }

    public int area() {
        return this.ancho * this.alto;
    }

    public int perimetro() {
        return (2 * this.ancho) + (2 * this.alto);
    }

    public boolean es_cuadrado() {
        return this.alto == this.ancho;
    }
}
