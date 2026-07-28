package ejercicio3;

import java.util.Random;
import java.util.ArrayList;

public class Rifa {
    private ArrayList<Tupla<String, Integer>> listaTupas;
    private int recaudado = 0;
    private int cantReservas = 0;
    private final int min_rifa;


    public Rifa(int entrada) {
        this.listaTupas = new ArrayList<>();
        this.min_rifa = entrada;
    }

    public void reservar(String nombre, int reserva) {
        if (reserva < min_rifa) {
            throw new IllegalArgumentException("ValueError: Monto insuficiente para reservar un número.");
        }
        cantReservas++;
        listaTupas.add(new Tupla(nombre, reserva));
        recaudado += reserva;
        System.out.println(cantReservas);
    }

    public int totalRecaudado() {
        return this.recaudado;
    }

    public void rifar() {
        Random rand = new Random();
        int enteroAleatorio = rand.nextInt(cantReservas);
        System.out.printf("(%d, '%s')", enteroAleatorio+1, listaTupas.get(enteroAleatorio).nombre);
    }
}
