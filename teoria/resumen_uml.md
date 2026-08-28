# Diagramas UML

## Diagramas de Clase

Asociación o "tiene" (flecha negra):
* Ejemplo: Profesor tiene Alumnos.
* Profesor ____> Alumnos
* No indica información sobre ciclos de vida.

Agregación o "instancias tienen ciclos de vida independientes" (rombo vacío con flecha sólida):
* Ejemplo: Club tiene Personas, pero los ciclos de vida son independientes.
* Club <>____> Personas
* Personas pueden existir sin que exista el Club y Club puede existir sin que existan Personas.
* Otro ejemplo: tenemos un constructor de una clase JuegoApp que recibe por parametro un Scanner `public JuegoApp(Scanner scanner)`. Ese `scanner` existe independientemente de la clase JuegoApp. Si destruyo `JuegoApp`, la instancia de `scanner` recibido por parametro sige existiendo.

Composición o "instancias tienen mismo ciclo de vida" (rombo lleno con flecha sólida):
* Ejemplo: Ventana (ventana de una compu, no de una casa) tiene el mismo ciclo de vida que BarraDeTitulo, AreaDeTexto, etc.
* Si cierro Ventana, se muere lo otro.
* Ventana <#>____> AreaDeTexto
* "Para que exista el objeto AreaDeTexto, debe existir el objeto Ventana".
* Otro ejemplo: retomamos `JuegoApp`; como instanciamos `Juego` cuando se instancia `JuegoApp`. Cuando se muera `JuegoApp`, se va a morir `Juego`. Sus ciclos de vida están relacionados.
```java
public class JuegoApp {

	private final Scanner scanner;
	private final Juego juego;

	public JuegoApp(Scanner scanner) {
		this.scanner = scanner;
		this.juego = new Juego();
		System.out.println("Instancia creada");
	}
}
```

En la sección de atributos *no poner aquellos que tienen una relación "tienen flechita"*. Es redundante. En cambio, si poner atributos de tipo `int` o `double`, o inclusive `String`, a pesar de que sea una clase.

Generalización o Herencia o "es" (flecha sólida con triangulo vacio):
* Ejemplo: Tren es un Vehículo.
* 
* Tren ____|> Vehículo

Realización o Intefaz o "implementa" (linea punteada con triangulo vacio):
* Ejemplo: Tren implementa Orientable.
* 
* Tren ----|> Orientable

Dependencia o "usa" (flecha punteada):
* Esta relación es entre *clases*, no instancias.
* Ejemplo, Calculadora usa BibliotecaDeFunciones
* Otro ejemplo: la clase `JuegoApp` usa (o depende) la clase `System`.
* *No es atributo* de una clase. Eso queda <u>reservado para asociacion o agregacion o composicion</u>.

## Diagramas de Secuencia

* Diagrama dinámico.

* Representa como interacturan instancias entre si.

* Características:

	* Recuadros con el nombre de la clase representa una instancia de esa clase (pueden haber más de una instancia de dicha clase).

	* Linea punteada: linea de vida.

	* Barra hueca de borde negro: es la caja de activación. Se muestra cuando el objeto está "despierto" haciendo cosas.

	* Flecha sólida de izquierda a derecha: la instancia de la izquierda le envía un "mensaje" a la clase de la derecha (utiliza un método o crea una instancia).

	* Linea punteada de derecha a izquierda: la instancia de la derecha le "responde" el mensaje a la instancia izquierda.

	* Flecha a sí mismo: una instancia invoca a un método de la misma instancia.

	* Caja `loop`: representa un loop.

	* Caja `alt`: representa un condicional.

	* Fecha negra al usuario: le muestra al usuario.

Ejemplos:

<img src="dds1.png">

<img src="dds2.png">
