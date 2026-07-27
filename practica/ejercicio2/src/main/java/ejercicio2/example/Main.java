package ejercicio2.example;

public class Main {
    public static void main(String[] args) {
        Rectangulo r1 = new Rectangulo(3,3);
        Rectangulo r2 = new Rectangulo(5,3);

        System.out.println(r1.area());
        System.out.println(r1.es_cuadrado());
        System.out.println(r1.perimetro());

        System.out.println("R2");

        System.out.println(r2.area());
        System.out.println(r2.es_cuadrado());
        System.out.println(r2.perimetro());
    }
}
