# Ejercicio 3 Guia 3

Dado el siguiente código, identificar qué principios se violan y proponer un diseño alternativo.

```java
public class Rectangulo {
    private int ancho;
    private int alto;

    public Rectangulo(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    public int getArea() {
        return ancho * alto;
    }
}

public class Cuboide extends Rectangulo {
    private int profundidad;

    public Cuboide(int ancho, int alto, int profundidad) {
        super(ancho, alto);
        this.profundidad = profundidad;
    }

    public int getVolumen() {
        return ancho * alto * profundidad;
    }
}
```

## Solución

Principio violado: DRY (Do not Repeat Yourself).

El método `getVolumen()` de la clase `Cuboide` se realiza la operación `ancho * alto`. Se puede aprobechar el método `getArea()` de la clase `Rectangulo` para no repetir código.

[Para mi tambien aplica la violación a "composición sobre herencia", pero en la solución propuesta no figura].

Diseño alternativo:

```java
public class Rectangulo {
    private int ancho;
    private int alto;

    public Rectangulo(int ancho, int alto) {
        this.ancho = ancho;
        this.alto = alto;
    }

    public int getArea() {
        return ancho * alto;
    }
}

public class Cuboide extends Rectangulo {
    private int profundidad;

    public Cuboide(int ancho, int alto, int profundidad) {
        super(ancho, alto);
        this.profundidad = profundidad;
    }

    public int getVolumen() {
        return super.getArea() * profundidad;
    }
}
```
