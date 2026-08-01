# Lista duplicante

Se desea implementar una clase ListaDuplicante<T>, que tenga los métodos:

add(T x), que agrega el elemento x al final de la lista dos veces.

get(int i), que obtiene el elemento que está en la posición i.

Basándose en la clase java.util.ArrayList<T>, implementar ListaDuplicante<T>:

Usando composición

Usando herencia

¿Qué ventajas y desventajas tiene cada una de las implementaciones?

# Diagrama UML Herencia

Se lee "ListaDuplicante es un ArrayList".

```mermaid
classDiagram
    class ArrayList~T~ {
        %% Clase base de la librería estándar
    }

    class ListaDuplicante~T~ {
        +get(index: int) T
        +add(element: T) boolean
    }

    ArrayList~T~ <|-- ListaDuplicante~T~ : Hereda de
```


# Diagrama UML Composición

```mermaid
classDiagram
    class ArrayList~T~ {
        %% Componente interno de la lista
    }

    class ListaDuplicante~T~ {
        -ArrayList~T~ duplicante
        +get(index: int) T
        +add(element: T) boolean
    }

    ListaDuplicante~T~  *-->  ArrayList~T~ : Se compone de
```

