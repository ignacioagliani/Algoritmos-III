package guia2.ejercicio2;

// Composición es "tiene-un": ListaDuplicante tiene un ArrayList como atributo privado, y
// expone solo los métodos que yo decido.

import java.util.ArrayList;

public class Composicion<T> {
    private ArrayList<T> duplicante = new ArrayList<>();

    public boolean add(T x) {
        duplicante.add(x);
        duplicante.add(x);
        return true;
    }

    public T get(int i) {
        return duplicante.get(i);
    }
}

/*
Ventaja:
    - Se puede reutilizar codigo.
    - Bajo acoplamiento.

Desventajas:
    - No se puede aprobechar el polimorfismo.
*/