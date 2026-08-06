package guia1.ejercicio5;

import java.util.Scanner;

public class CajaDeAhorro {
    private static final String ERR_MONTO = "Mostro, queres ingresar cero o un numero negativo. Salí de acá, seco!";
    private static final String ERR_MESES = "ERROR! Cantidad negativa de meses";
    private static final String MSG_INGRESO = "Según tu capital, el monto a ingresar es %f. Estás de acuerdo? Introducir 's' para confirma o 'n' para declinar (ambos casos en minuscula)\n";
    private static final String MSG_SI_O_NO = "ERROR: tenes dos opciones negrito, 's' o 'n'. Apretaste cualquier cosa.";
    private static final float tasaInteresAnual = 19.0F;
    private static final String MSG_SALDO_INSUFICIETE = "Error! Saldo Insuficiente!";

    private float saldo;

    public CajaDeAhorro(float saldo) {
        this.saldo = saldo;
    }

    public void ingresarConInteres(float monto, int meses) {
        if (monto <= 0) {
            throw new IllegalArgumentException(ERR_MONTO);
        }
        if (meses < 0) {
            throw new IllegalArgumentException(ERR_MESES);
        }

        float intereses = calcularInteres(monto, meses);
        System.out.printf(MSG_INGRESO, intereses + monto);
        Scanner teclado = new Scanner(System.in);
        char respuestaUsuario = teclado.next().charAt(0);

        if (respuestaUsuario == 's') {
            saldo += intereses + monto;
        } else if (respuestaUsuario == 'n') {
            return;
        } else {
            throw new IllegalArgumentException(MSG_SI_O_NO);
        }
    }

    public void ingresarDineroSinInteres(float monto) {
        if (monto <= 0 ) {
            throw new IllegalArgumentException(ERR_MONTO);
        }
        this.saldo += monto;
    }

    public void decrementarSaldo(float monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException(ERR_MONTO);
        }
        if (this.saldo < monto) {
            throw new IllegalArgumentException(MSG_SALDO_INSUFICIETE);
        }
        this.saldo -= monto;
    }

    public float getSaldo() {
        return this.saldo;
    }

    private float calcularInteres(float capital, int meses) {
        return (capital * meses * tasaInteresAnual) / (12 * 100);
    }
}
