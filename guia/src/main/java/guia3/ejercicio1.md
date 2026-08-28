# Ejercicio 1 Guia 3

Dado el siguiente código, identificar qué principios se violan y proponer un diseño alternativo.
```java
public class Auto {
    private boolean moviendo;

    public void mover() {
        moviendo = !moviendo;
    }

    public boolean enMovimiento() {
        return moviendo;
    }
}
```

## Solución

Se violan:

- POLA (Principle of Least Astonishment): el método `mover` solo cambia el estado de `moviendo`. El nombre no describe el accionar de lo que realmente hace. Un nombre mejor es `cambiarEstadoMovimiento`.

```java
public class Auto implements Movible {
    private boolean moviendo;

    public void cambiarEstadoMovimiento() {
        moviendo = !moviendo;
    }

    public boolean enMovimiento() {
        return moviendo;
    }
}
```
