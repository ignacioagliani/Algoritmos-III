# Polimorfismo

## Polimorfismo por Sobrecarga

Mismo nombre de función, distintas firmas.

```java
public int sumar(int a, int b) { return a + b; }
public double sumar(double a, double b) { return a + b; }
public float sumar(float a, float b) { return a + b; }
```

## Polimorfismo por Coersión

Se fuerza que un dato de un tipo sea convertido a otro tipo.

```java
public class Main {
    private static double sumar(double a, double b) { return a + b; }

    public static void main(String[] args) {
        int x = 10;
        int y = 15;
        double suma = sumar(x, y); // De int a double
    }
}
```

## Polimorfismo Paramétrico

Utiliza genéricos que luego serán remplazados por algún tipo de dato.

```java
public interface Lista<T> {
    boolean estaVacia();
    T borrarPrimero();
    void insertarPrimero(T);
    // ...
};
```

## Polimorfismo por Inclusión (el más frecuente)

Dos o más clases implementan una interfaz.

```java
public class ListaEnlazada implements Lista {};
public class ListaDinamica implements Lista {};

public class Main {
    private static final Lista compra = new ListaEnlazada();

    public static void main(String[] args) {
        compra.insertarPrimero("Tomates Perita");
        // Acá está el polimorfismo: no se de qué subtipo es esa lista.
    }
}
```
