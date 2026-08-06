# Ejercicio 5 Guia 1

Diseñar e implementar una caja de ahorro, donde el usuario pueda ingresar su dinero y conocer la cantidad a retirar en x meses segun el intereses actual, luego de calcular el saldo a recibir, el usuario puede elgir si depositar el dinero o no. Una vez depositado, el deposito más los intereses ganados se suman a los ahorros del usuario. Adicionalmente diseñar un sistema bancario donde diferentes cuentas puedan ser creadas, interactuar y transferirse dinero.

## Planteamiento de la Solución

Clase "CajaDeAhorro":

* Atributos:
    * tasaInteres: float
    * saldo: float

* Métodos:
    * ingresarConInteres(float monto, int meses): void // 
    * calcularInteres(float monto, int meses): float

Clase "Usuario":

* Atributos:
    * cbu: int
    * cuenta: CajaDeAhorro
    * banco: Banco

* Métodos:
    * ingresarDineroConInteres(float monto, int meses): void
    * ingresarDineroSinInteres(float monto): void
    * transferir(float monto, int cbu): void
    * decrementarSaldo(float saldo): void
    * getSaldo(): float

Clase "Banco":

* Atributos:
    * nombre: String
    * clientes: BaseDatoClientes

* Métodos:
    * transferir(int cbuOrigen, int cbuDestino, float monto)

Clase "Banco":

* Atributos:
    * nombre: String
    * clientes: Map<int, Usuario>

* Métodos:
    * transferir(int cbuOrigen, int cbuDestino, float monto)

Clase "BaseDatosClientes":

* Atributos:
    * clientes: Map<int, Usuario>

* Métodos:
    * addCliente(int cbu, Usuario cliente): void
    * existeCbu(int cbu): boolean
    * getCliente(int cbu): Usuario

## Diagrama UML

```mermaid
classDiagram
    class Banco {
        -String nombre
        -BaseDatoClientes clientes
        +Banco(nombreBanco, db)
        +transferir(cbuOrigen, cbuDestino, monto) void
    }

    class BaseDatoClientes {
        -Map~Integer, Usuario~ clientes
        +addCliente(cbu, cliente) void
        +existeCbu(cbu) boolean
        +getCliente(cbu) Usuario
    }

    class Usuario {
        -int cbu
        -CajaDeAhorro cuenta
        -Banco banco
        +Usuario(dineroInicial, cbu, banco, db)
        +ingresarDineroConInteres(monto, meses) void
        +ingresarDineroSinInteres(monto) void
        +transferir(monto, cbu) void
        +decrementarSaldo(monto) void
        +getSaldo() float
    }

    class CajaDeAhorro {
        -float saldo
        +CajaDeAhorro(saldo)
        +ingresarConInteres(monto, meses) void
        +ingresarDineroSinInteres(monto) void
        +decrementarSaldo(monto) void
        +getSaldo() float
        -calcularInteres(capital, meses) float
    }

    Usuario *-- CajaDeAhorro : tiene
    Usuario --> Banco : es cliente de
    Banco o-- BaseDatoClientes : usa
    BaseDatoClientes --> Usuario : registra
```