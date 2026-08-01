package guia1.ejercicio2;

import guia1.ejercicio2.Mensaje;
import guia1.ejercicio2.Usuario;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Usuario yo = new Usuario("Ignacio Agliani");
        Usuario monti = new Usuario("Monti");

        yo.enviarMensaje(monti, "Che gordo vamos a tomar unos mates?");
        monti.enviarMensaje(yo, "Dale de una.");

        List<Mensaje> historial = yo.verHistorial(monti);
        for (Mensaje msj : historial) {
            msj.verMensaje();
        }
    }
}
