package ejercicio3;

public class Tupla <T,C> {
    private T nombre;
    private C valor;

    public Tupla(T name, C value) {
        this.nombre = name;
        this.valor = value;
    }

    public void setNombre(T nuevoNombre) {
        this.nombre = nuevoNombre;
    }

    public void setValor(C nuevoValor) {
        this.valor = nuevoValor;
    }

    public T getNombre() {
        return this.nombre;
    }

    public C getValor() {
        return this.valor;
    }
}
