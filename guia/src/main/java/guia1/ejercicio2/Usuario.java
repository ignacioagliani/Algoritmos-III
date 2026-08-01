package guia1.ejercicio2;

import java.util.HashMap;
import java.util.List;

public class Usuario {
    private final String nombre;
    private HashMap<Usuario, Chat> historial;
    private final String ERR_NO_AGENDADO = "El contanco no está agendado.";

    public Usuario(String name) {
        this.nombre = name;
        this.historial = new HashMap<>();
    }

    public List<Mensaje> verHistorial(Usuario contacto) {
        if (!historial.containsKey(contacto)) {
            throw new IllegalArgumentException(ERR_NO_AGENDADO);
        }
        return this.historial.get(contacto).getListaMensajes();
    }

    public String verNombre() {
        return this.nombre;
    }

    public void enviarMensaje(Usuario destinatario, String contenido) {
        Mensaje msg = new Mensaje(contenido, this, destinatario);
        if (!historial.containsKey(destinatario)) {
            Chat nuevoChat = new Chat(this, destinatario, msg);

            historial.put(destinatario, nuevoChat);
            destinatario.historial.put(this, nuevoChat);
        } else {
            Chat chat = historial.get(destinatario);

            chat.agregarMensaje(msg);
        }
    }
}
