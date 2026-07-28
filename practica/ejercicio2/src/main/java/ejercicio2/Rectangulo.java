package ejercicio2;

public class Rectangulo {
    private final int alto;
    private final int ancho;

    public Rectangulo(int alturaRectangulo, int anchoRectangulo) {
        this.alto = alturaRectangulo;
        this.ancho = anchoRectangulo;
    }

    public int area() {
        return this.ancho * this.alto;
    }

    public int perimetro() {
        return (2 * this.ancho) + (2 * this.alto);
    }

    public boolean esCuadrado() {
        return this.alto == this.ancho;
    }
}
