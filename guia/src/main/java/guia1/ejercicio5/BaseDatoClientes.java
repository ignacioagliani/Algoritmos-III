package guia1.ejercicio5;

import guia1.ejercicio4.Cliente;

import java.util.HashMap;
import java.util.Map;

public class BaseDatoClientes {
    private static final String MSG_NO_EXISTE_CBU = "Error! No existe CBU.";

    private Map<Integer, Usuario> clientes;

    public BaseDatoClientes() {
        this.clientes = new HashMap<>();
    }

    public void addCliente(int cbu, Usuario cliente) {
        this.clientes.put(cbu, cliente);
    }

    public boolean existeCbu(int cbu) {
        return this.clientes.containsKey(cbu);
    }

    public Usuario getCliente(int cbu) {
        if (!this.existeCbu(cbu)) {
            throw new IllegalArgumentException(MSG_NO_EXISTE_CBU);
        }
        return this.clientes.get(cbu);
    }
}
