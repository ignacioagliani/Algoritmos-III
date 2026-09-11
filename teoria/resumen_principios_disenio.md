# Principios De Diseño

## YAGNI: You Ain't Gonna Need It

Solo agregar funcionalidad si es necesaria.

## KISS: Keep It Simple, Stupid!

```python
def par(n: int) -> bool:
    # Decrecimiento exponencial de aura
    n = abs(n)

    if n > 2:
        return par(n - 2)
    if n == 0:
        return True
    else:
        return False

def par(n: int) -> bool:
    # Farmea aura
    return n % 2 == 0
```

## DRY: Don't Repeat Yourself

```python
# Verga Total
def retirar(dinero_disponible: int, monto: int):
    if monto < 0:
        raise ValueError("Error de monto")
    dinero_disponible -= monto

def depositar(dinero_disponible: int, monto: int):
    if monto < 0:
        raise ValueError("Error de monto")
    dinero_disponible += monto

# Aceptable
def es_valido_monto(dinero_disponible: int, monto: int):
    if dinero_disponible < monto: raise ValueError("Error de Monto")

def retirar(dinero_disponible: int, monto: int):
    es_valido_monto(dinero_disponible, monto)
    dinero_disponible -= monto

def depositar(dinero_disponible: int, monto: int):
    es_valido_monto(dinero_disponible, monto)
    dinero_disponible += monto
```

## POLA: Principle of Least Astonishment

Un programa debe funcionar como es esperado.

```python
def obtener_mayor(arreglo: list[int]) -> int:
    # Se supone que devuelve el máximo, pero devuelve el mínimo
    return min(arreglo)
```

## KOP: Knuth’s Optimization Principle

No optimizar prematuramente. Optimizar si al medir el rendimiento, hay una mejora que amerite la optimización.

## SoC: Separation of Concerns

Se basa en dividir el programa en partes independientes que abordan distintos aspectos, como la lógica de negocio, persistencia de información o interfaz para el usuario.

## Alta Cohesión

Las partes relacionadas en un código deben estar cerca entre sí:

```python
# Mal
def funcion():
    x = 10
    # Mucho código (a esta altura ya ni se cuanto valía x)
    print(x)

# Bien
def funcion():
    # Bla bla bla
    x = 10
    print(x)
    # Bla bla bla
```

## Bajo Acoplamiento

Clases deben depender lo menos posible una de otra (si cambio una de las clases, otra clase totalmente diferente se ve afectada? En caso afirmativo, está mal).
```python
# Mal: Saludador depende de cliente
class Cliente:
    def nombre(self):
        return self.nombre

class Saludador:
    def saludar(self, cliente: Cliente):
        print(f"Hola {cliente.nombre}")

# Bien: Saludador y Cliente no dependen entre sí. Notar que se viola EDP.
class Cliente:
    def nombre(self):
        return self.nombre

class Saludador:
    def saludar(self, nombre):
        print(f"Hola {nombre}")
```

## TDA: Tell, Don't Ask

La lógica de validar que se pueda usar un método debe estar definida dentro del mismo método.

```python
# Malo, feo, caca
class Auto:
    def tiene_nafta(self):
        return self.nafta > 0

    def poner_en_marcha(self):
        self.en_marcha = True

class Persona:
    def manejar(self, auto: Auto):
        if auto.tiene_nafta():
            auto.poner_en_marcha()

# +10.000 social credit
class Auto:
    def tiene_nafta(self):
        return self.nafta > 0

    def poner_en_marcha(self):
        if self.tiene_nafta():
            self.en_marcha = True

class Persona:
    def manejar(self, auto: Auto):
        auto.poner_en_marcha()
```

## PoLK: Principle of Least Knowledge (o Ley de Demeter)

Una clase debe conocer lo menos posible los atributos internos de la otra.

```python
# Wrong, do it again (if you don't eat your meet, you can't have any pudding)
class ListaSupermercado:
    def devolver_lista(self):
        return self.lista

class Cliente:
    def agregar_pruducto(self, producto):
        # Puede acceder directamente al atributo interno 'lista' del carrito
        self.lista_super.devolver_lista().append(producto)

# Bien:
class ListaSupermercado:
    def agregar_al_carrito(self, producto):
        self.lista.append(producto)

class Cliente:
    def agregar_producto(self, producto):
        self.lista_super.agregar_al_carrito(producto)
```

## EDP: Explicit Dependencies Principle

Una clase y sus métodos deben recibir como parametros los objetos que van a usar y no asumir que están disponibles.

```java
// Acá no zafo de hacerlo en java
public class Colegio {
    public void imprimirCalificaciones(Alumno[] alumnos) {
        for (Alumno alumno : alumnos) {
            System.out.println(alumno.obtenerCalificaciones());
        }
    }
}

// Esperable
public class Colegio {
    private static final PrintStream out;

    public void imprimirCalificaciones(Alumno[] alumnos) {
        for (Alumno alumno : alumnos) {
            this.out.println(alumno.obtenerCalificaciones());
        }
    }
}
```

## SRP: Single Responsibility Principle

Cada clase debe tener solo una responsabilidad.

```python
# No
class Empleado:
    def atender(self):
        # ...
    def limpiar(self):
        # ...
    def cuidar_local(self):
        # ...
    def reponer_gondola(self):
        # ...

# Si
class Cajero:
    def atender(self):
        # ...

class Maestranza:
    def limpiar(self):
        # ...

class Seguridad:
    def cuidar_local(self):
        # ...

class Repositor:
    def reponer_gondola(self):
        # ...
```

## OCP: Open/Closed Principle

Se debe permitir agregar nuevas funcionalidades sin alterar el código ya escrito:

```python
class Jugador:
    # Mal. Si añaden un nuevo jugador, tengo que modificar todos los métodos
    def obtener_dinero(self):
        if self.nombre == "Michael":
            return 1000000
        elif self.nombre == "Franklin":
            return 10000
        elif self.nombre == "Trevor":
            return 2
        else:
            raise ValueError("Personaje Inexistente")

    def obtener_misiones_pendientes(self):
        if self.nombre == "Michael":
            return 2
        elif self.nombre == "Franklin":
            return 10
        elif self.nombre == "Trevor":
            return 3
        else:
            raise ValueError("Personaje Inexistente")

# Mejor.
class Personaje:
    def __init__(self, dinero, misiones_pendientes):
        self.dinero = dinero
        self.misiones_pendientes = misiones_pendientes

    def obtener_dinero(self):
        return self.dinero

    def obtener_misiones_pendientes(self):
        return self.misiones_pendientes

# Herencia en Python (Michael es Personaje)
class Michael(Personaje):
    def __init__(self, dinero, misiones_pendientes):
        pass

class Franklin(Personaje):
    def __init__(self, dinero, misiones_pendientes):
        pass
        
class Trevor(Personaje):
    def __init__(self, dinero, misiones_pendientes):
        pass

class Lester(Personaje):
    def __init__(self, dinero, misiones_pendientes):
        pass
```

## LSP: Liskov Substitution Principle

Al crear una nueva clase que herede métodos de otra, ninguno de los métodos anteriores debe romper:

```python
# Mal
class JuegoDeMesa:
    def tirar_dados():
        # ...
    def mezclar_cartas():
        # ...

class Truco(JuegoDeMesa):
    def tirar_dados():
        raise Exception("El truco no se juega con dados")

# Posible Solución: crear clases diferentes y que cada subclase herede de la correspondiente
class JuegoCartas:
    def mezclar_cartas():
        # ...

class JuegoDados:
    def tirar_dados():
        # ...

class Truco(JuegoCartas):
    # ...

class Generala(JuegoDados)
```

## ISP: Interface Segregation Principle

Los métodos de una clase no deben usar clases cuyos métodos no son usados por la clase que estamos implementando.


```java
// Mal: Valet usa Auto, pero no usa el método llenarTanque
public class Auto {
    public void conducir();
    public void llevarTanque();
}

public class Valet {
    public void estacionar(Auto auto) { auto.conducir(); }
}

// Bien
public interface Conducible { conducir(); }
public interface Naftero { llenarTanque(); }

public class Auto implements Conducible, Naftero {
    public void conducir() { ... };
    public void llenarTanque() { ... };

}

public class Valet {
    public void estacionar(Conducible conducible) {conducible.conducir(); }
}

public class EstacionServicio {
    public void llenarTanque(Naftero naftero) { naftero.llenarTanque(); }
}
```

## DIP: Dependency Inversion Principle

Se debe evitar que clases dependan de otras clases, usando abstracciones (interfaces).

```java
// Mal
public class Auto {
    public void conducir();
}

public class Valet {
    public void estacionar(Auto auto) { auto.conducir(); }
}

// Bien
public interface Conducible { conducir(); }

public class Auto implements Conducible {
    public void conducir();
}

public class Valet {
    public void estacionar(Conducible conducible) {conducible.conducir(); }
}
```

## Preferir Composición sobre Herencia

Evitar usar la herencia cuando se pueda, prefiriendo usar interfaces.