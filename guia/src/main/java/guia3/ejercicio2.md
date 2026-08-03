# Ejercicio 2 Guia 3

Dado el siguiente código, identificar qué principios se violan y proponer un diseño alternativo.
```java
public class CarritoDeCompras {
    private List<Item> items;

    public List<Item> getItems() {
        return items;
    }
}

public class ServicioWeb {
    public agregarAlCarrito(CarritoDeCompras carrito, Item item) {
        carrito.getItems().add(item);
    }
}
```

## Solución

- PoLK (Principle of Least Knowledge): desde el método `agregarAlCarrito` de la clase `ServicioWeb` se invoca al método `add` para añadir un elemento al carro. En su lugar, la clase `CarritoDeCompras` debería proveer un método que agregue al carrito el item de manera abstracta para el resto de las clases para también evitar que el cliente cambie el estado de `CarritoDeCompras` de manera indevida.

```java
public class CarritoDeCompras {
    private List<Item> items;

    public void agregar(Item item) {
        return items.add(item);
    }
}

public class ServicioWeb {
    public agregarAlCarrito(CarritoDeCompras carrito, Item item) {
        carrito.agregar(item);
    }
}
```
