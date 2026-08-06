# Ejercicio 3 Guia 2

Diseñar el modelo de objetos e implementar un sistema que funcione como un registro de todos los alumnos y docentes de la FIUBA.

Cualquier integrante de FIUBA tiene un nombre y DNI. No puede haber dos personas con el mismo DNI. Un integrante puede ser alumno o docente.

Los alumnos tienen número de padrón o legajo. No puede haber dos alumnos con el mismo número de padrón.

Los docentes también tienen un número de legajo (independiente del de los alumnos). No puede haber dos docentes con el mismo número de legajo.

El sistema debe permitir: cargar un nuevo integrante, listar todos los alumnos (con todos sus datos), listar todos los docentes (con todos sus datos).

## Planificación de la Solución

### Clases e Inferfaces

Clase "Fiuba" con atributos y métodos:
    - Alumnos: de tipo "Map<int, IntegranteFIUBA>".
    - Docentes: de tipo "Map<int, IntegranteFIUBA>".

    + cargarIntegrante(String nombre, int dni, int tipo); // 0 alumno, 1 docente.
    + listarAlumnos()
    + listarDocentes()
    - existeLegajo(int, Collection<IntegranteFiuba>): boolean

Interfaz "IntegranteFIUBA", métodos:
    + verIntegrante()
    + getLegajo()

Clase "alumno" que implementa "IntegranteFIUBA" con los atributos:
    - String nombre
    - int    dni
    - int    legajo

Clase "docente" que implementa "IntegranteFIUBA" con los atributos:
    - String nombre
    - int    dni
    - int    legajo

Enumerativo "TipoIntegrante":
* ALUMNO
* DOCENTE

## Diagrama UML

```mermaid
classDiagram
    class IntegranteFiuba {
        <<interface>>
        +verIntegrante() void
        +getLegajo() int
    }

    class Alumno {
        -String nombre
        -int dni
        -int legajo
        +Alumno(nombre, dni, legajo)
        +verIntegrante() void
        +getLegajo() int
    }

    class Docente {
        -String nombre
        -int dni
        -int legajo
        +Docente(nombre, dni, legajo)
        +verIntegrante() void
        +getLegajo() int
    }

    class TipoIntegrante {
        <<enumeration>>
        ALUMNO
        DOCENTE
    }

    class Fiuba {
        -Map~Integer, IntegranteFiuba~ alumnos
        -Map~Integer, IntegranteFiuba~ docentes
        +cargarIntegrante(nombre, dni, legajo, tipo) void
        +listarAlumnos() void
        +listarDocentes() void
        -existeLegajo(legajo, integrantes) boolean
    }

    IntegranteFiuba <|.. Alumno : Implementa
    IntegranteFiuba <|.. Docente : Implementa
    Fiuba *--  IntegranteFiuba : contiene
    Fiuba ..> TipoIntegrante : usa
```
