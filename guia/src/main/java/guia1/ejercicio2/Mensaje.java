package guia1.ejercicio2;

public class Mensaje {
    private final String contenido;
    private final Usuario enviador;
    private final Usuario receptor;

    public Mensaje(String texto, Usuario usuarioEnvia, Usuario usuarioRecibe) {
        this.contenido = texto;
        this.enviador = usuarioEnvia;
        this.receptor = usuarioRecibe;
    }

    public void verMensaje() {
        System.out.printf("Usuario %s envía a %s el mensaje '%s'\n", enviador.verNombre(), receptor.verNombre(), contenido);
    }
}
