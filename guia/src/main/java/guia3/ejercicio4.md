Dado el siguiente código, identificar qué principios se violan y proponer un diseño alternativo.

```java
public class CuentaBancaria {
    private int saldo;

    public void depositar(int cantidad) {
        saldo += cantidad;
    }

    public void retirar(int cantidad) {
        saldo -= cantidad;
    }

    public int obtenerSaldo() {
        return saldo;
    }
}

public class CajeroAutomatico {
    private CuentaBancaria cuenta;

    public void retirarDinero(int cantidad) {
        if (cuenta.obtenerSaldo() >= cantidad) {
            cuenta.retirar(cantidad);
            System.out.println(cantidad + " retirados exitosamente.");
        } else {
            System.out.println("Fondos insuficientes.");
        }
    }
}
```
Se viola TDA: el método retirarDinero no debe validar con ifs si el estado del saldo es correcto. Esas validaciones las debe hacer la clase CuentaBancaria.

Se viola POLA: el usuario puede depositar o retirar un numero negativo de dinero, lo cual es un comportamiento inesperado.

Diseño alternativo:
```java
public class CuentaBancaria {
    private int saldo;
    private final static String ERR_SALDO = "Saldo Invalido";

    public void depositar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException(ERR_SALDO);
        }
        saldo += cantidad;
    }

    public void retirar(int cantidad) {
        if (cantidad <= 0 || this.saldo < cantidad) {
            throw new IllegalArgumentException(ERR_SALDO);
        }
        saldo -= cantidad;
    }

    public int obtenerSaldo() {
        return saldo;
    }
}

public class CajeroAutomatico {
    private CuentaBancaria cuenta;

    public void retirarDinero(int cantidad) {
        cuenta.retirar(cantidad);
        System.out.println(cantidad + " retirados exitosamente.");
    }
}
```
