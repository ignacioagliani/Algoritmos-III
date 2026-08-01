package guia2.ejercicio1;

/*
Figura es una interfaz y Circulo, Cuadrado y Rectangulo son implementaciones de
dicha interfaz.

Figura es una interfaz, no una clase abstracta ni clase.

No es una clase abstracta, ya que no hay ningún estado ni comportamiento compartido entre Circulo, Cuadrado y Rectangulo
(cada uno tiene atributos completamente distintos: radio vs lado vs lado1+lado2), y no hay ninguna implementación de area()
que se pueda reutilizar entre ellos.

No es una clase común, ya que si Figura fuera una clase concreta (no abstracta), se podría hacer new Figura() directamente,
lo cual no tiene sentido, ya que el concepto figura es tan vago que no se podría calcular el área genericamente.

Hay comportamiento polimorfico por inclusion en la linea 3, donde sese crea una instancia de ArrayList, la cual es una
implementación de la interfaz List.
Desde las líneas 4-6 hay polimorfisto por inclusion, ya que se instancian varias clases, las cuales implementan la misma interfaz.
En la linea 12-13 hay polimorfismo por inclusion, debido a que en el ciclo for se hace una llamada al metodo area, el cual
dependiendo con que figura se llame, va a calcular de una determinada manera.

Diagrama de clases en README.

Implementacion:
// Figura.java

public interface Figura {
    double area();
}

// Circulo.java

public class Circulo implements Figura {
    private int radio;

    public Circulo(int radio) {
        this.radio = radio;
    }

    public double area() {
        return Math.PI * radio * radio;
    }
}

// Cuadrado.java

public class Cuadrado implements Figura {
    private int lado;

    public Cuadrado(int lado) {
        this.lado = lado;
    }

    public double area() {
        return lado * lado;
    }
}

// Rectangulo.java

public class Rectangulo implements Figura {
    private int lado1;
    private int lado2;

    public Rectangulo(int lado1, int lado2) {
        this.lado1 = lado1;
        this.lado2 = lado2;
    }

    public double area() {
        return lado1 * lado2;
    }
}

*/
