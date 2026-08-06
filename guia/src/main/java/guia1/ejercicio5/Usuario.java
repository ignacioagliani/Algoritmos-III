package guia1.ejercicio5;

public class Usuario {
    private final int cbu;
    private final CajaDeAhorro cuenta;
    private Banco banco;

    public Usuario(float dineroInicial, int cbu, Banco banco, BaseDatoClientes db) {
        this.cuenta = new CajaDeAhorro(dineroInicial);
        this.cbu = cbu;
        this.banco = banco;
        db.addCliente(cbu, this);
    }

    public void ingresarDineroConInteres(float monto, int meses) {
        this.cuenta.ingresarConInteres(monto, meses);
    }

    public void ingresarDineroSinInteres(float monto) {
        this.cuenta.ingresarDineroSinInteres(monto);
    }

    public void transferir(float monto, int cbu) {
        this.banco.transferir(this.cbu, cbu, monto);
    }

    public void decrementarSaldo(float saldo) {
        this.cuenta.decrementarSaldo(saldo);
    }

    public float getSaldo() {
        return this.cuenta.getSaldo();
    }
}
