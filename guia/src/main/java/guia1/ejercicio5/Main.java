package guia1.ejercicio5;

public class Main {
    public static void main(String[] args) {
        BaseDatoClientes bd = new BaseDatoClientes();

        Banco rio = new Banco("Banco Rio",bd);
        Banco galicia = new Banco("Galicia",bd);

        Usuario yo = new Usuario(10000, 1234,rio, bd);
        Usuario monti = new Usuario(20000, 443, galicia, bd);

        yo.transferir(500, 443);

        System.out.println(yo.getSaldo());
        System.out.println(monti.getSaldo());

        yo.ingresarDineroConInteres(1000,12);
        System.out.println(yo.getSaldo());
    }
}
