package guia1.ejercicio2;

import java.util.ArrayList;
import java.util.List;

public class Chat {
    private final Usuario user1;
    private final Usuario user2;
    private List<Mensaje> listaMensajes;

    public Chat(Usuario user1, Usuario user2, Mensaje msg) {
        this.user1 = user1;
        this.user2 = user2;
        this.listaMensajes = new ArrayList<>();
        this.listaMensajes.add(msg);
    }

    public List<Mensaje> getListaMensajes() {
        return this.listaMensajes;
    }

    public void agregarMensaje(Mensaje msg) {
        this.listaMensajes.add(msg);
    }
}
