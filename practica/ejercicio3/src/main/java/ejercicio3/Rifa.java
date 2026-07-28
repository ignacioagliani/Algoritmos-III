package ejercicio3;

import java.util.List;
import java.util.Random;
import java.util.ArrayList;

public class Rifa {
    private List<Tupla<String, Integer>> listaTuplas;
    private int recaudado = 0;
    private int cantReservas = 0;
    private final int minRifa;


    public Rifa(int entrada) {
        this.listaTuplas = new ArrayList<>();
        this.minRifa = entrada;
    }

    public int reservar(String nombre, int reserva) {
        if (reserva < minRifa) {
            throw new IllegalArgumentException("ValueError: Monto insuficiente para reservar un número.");
        }
        cantReservas++;
        listaTuplas.add(new Tupla<>(nombre, reserva));
        recaudado += reserva;
        return cantReservas;
    }

    public int totalRecaudado() {
        return this.recaudado;
    }

    public String rifar() {
        Random rand = new Random();
        int enteroAleatorio = rand.nextInt(cantReservas);
        return "(" + (enteroAleatorio+1) + ", " + listaTuplas.get(enteroAleatorio).getNombre() + ")";
    }
}
