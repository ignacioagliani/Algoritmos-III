# Ejercicio 5 Guia 3

Dado el siguiente código, identificar qué principios se violan y proponer un diseño alternativo.

```java
public class Empleado {
    public final String nombre;
    public final String apellido;
    public final int edad;

    public Empleado(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }

    public void mostrarInfo() {
        System.out.printf("%s, %s tiene %d años.\n", apellido, nombre, edad);
    }
}
```

## Solución

Se viola EDP (Explicit Dependencies Principle), ya que se asume que `System.out` siempre está disponible. Solución: pasarle el PrintfStream por parametro al método que se encarga de imprimir el mensaje.

También se viola SRP (Single Responsibility Principle), ya que la clase, además de almacenar la información del empleado, la imprime. Solución: mover `mostrarInfo` a otra clase.

```java
public class Empleado {
    public final String nombre;
    public final String apellido;
    public final int edad;

    public Empleado(String nombre, String apellido, int edad) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
    }
}

public class MostrarInfo {
    public mostrarInfo(Empleado empleado, PrintStream out) {
        out.printf("%s, %s tiene %d años.\n", empleado.apellido, empleado.nombre, empleado.edad);
    }
}
```
