package guia1.ejercicio5;


public class Banco {
    private String nombre;
    private BaseDatoClientes clientes;

    public Banco(String nombreBanco, BaseDatoClientes db) {
        this.nombre = nombreBanco;
        this.clientes = db;
    }

    public void transferir(int cbuOrigen, int cbuDestino, float monto) {
        Usuario origen = this.clientes.getCliente(cbuOrigen);
        Usuario destino = this.clientes.getCliente(cbuDestino);

        origen.decrementarSaldo(monto);
        destino.ingresarDineroSinInteres(monto);
    }
}
