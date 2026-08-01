package guia2.ejercicio2;

import java.util.ArrayList;

// Herencia es "es-un" (ListaDuplicante es un ArrayList, extiende su interfaz completa).

public class Herencia<E> extends ArrayList<E> {

    @Override
    public boolean add(E x) {
        super.add(x);
        super.add(x);
        return true;
    }

    @Override
    public E get(int i) {
        return super.get(i);
    }
}

/*
Ventaja:
    - Se puede reutilizar codigo..
    - Permite aprobechar polimorfismo.

Desventajas:
    - Acoplamiento fuerte a los detalles internos de ArrayList.
*/