# Ejercicio 1 Guia 1

Diseñar e implementar un sistema que permita contabilizar las materias aprobadas de un plan de estudios de FIUBA.

Cada materia de FIUBA tiene un código, un nombre y una cantidad de créditos, y puede ser obligatoria u optativa.

Una carrera está compuesta por un listado de materias (que pueden ser obligatorias u optativas), y una cantidad mínima de créditos. Para terminar la carrera hay que aprobar todas las materias obligatorias y además cumplir la cantidad de créditos.

El sistema ofrece sus servicios a múltiples usuarios. Cada usuario puede cursar cero, una o más carreras. El sistema debe permitir al usuario inscribirse a una carrera, marcar materias como aprobadas y consultar el estado de cada una de sus carreras.

# Diagrama UML

```mermaid
classDiagram
    class Materia {
        -int codigo
        -String nombre
        -double creditos
        -boolean esObligatoria
        +Materia(codigo, nombre, creditos, esObligatoria)
        +getCreditos() double
    }

    class Carrera {
        -List~Materia~ materiasObligatorias
        -List~Materia~ materiasNoObligatorias
        -double minCreditos
        -String nombre
        +Carrera(nombre, minCreditos, materiasObligatorias, materiasNoObligatorias)
        +devolverEstado(materiasAprobadas List~Materia~) double
    }

    class Usuario {
        -List~Carrera~ carrerasCursando
        -List~Materia~ materiasAprobadas
        -int legajo
        +Usuario(legajo)
        +inscribirCarrera(carrera Carrera) void
        +marcarAprobada(materia Materia) void
        +consultarEstadoCarrera(carrera Carrera) double
    }

    Usuario "1" --> "0..*" Carrera : carrerasCursando
    Usuario "1" --> "0..*" Materia : materiasAprobadas
    Carrera "1" o-- "0..*" Materia : materiasObligatorias
    Carrera "1" o-- "0..*" Materia : materiasNoObligatorias
```

Asociación simple (flecha normal -->) para Usuario → Carrera y Usuario → Materia:
Un Usuario solo referencia estos objetos, no los posee ni controla su ciclo de vida. Una Carrera existe independientemente de que algún usuario esté inscripto en ella (de hecho la puede compartir con miles de otros usuarios), y una Materia aprobada tampoco le "pertenece" al usuario — es la misma instancia que vive en el plan de estudios de la Carrera. Es una relación de "conozco a" / "tengo una referencia a", nada de contención.

Agregación (diamante hueco o--) para Carrera → Materia (materiasObligatorias y materiasNoObligatorias):
Acá sí hay un "todo-parte" — la carrera está compuesta por esas materias, es su plan de estudios. Pero usé agregación y no composición (diamante lleno) porque en el dominio real de FIUBA una misma materia puede pertenecer a más de un plan de carrera (por ejemplo "Análisis Matemático" está en varias carreras), y las instancias de Materia se crean por afuera y se pasan al constructor de Carrera — no las crea ni destruye la carrera. Composición implicaría que si se borra la Carrera, sus materias dejan de existir, y eso no es cierto acá: las materias tienen vida propia e independiente.

Resumen: agregación cuando hay semántica de "está compuesto por" pero las partes pueden vivir sin el todo y compartirse; asociación simple cuando es solo una referencia sin ninguna relación de contención.