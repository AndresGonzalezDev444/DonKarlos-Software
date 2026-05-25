
package Modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class PedidoPrototipo {
    private int numeroMesa;
    private String codigoPedido;
    private int total;

    public PedidoPrototipo(int numeroMesa, String codigoPedido, int total) {
        this.numeroMesa = numeroMesa;
        this.codigoPedido = codigoPedido;
        this.total = total;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public String getCodigoPedido() {
        return codigoPedido;
    }
    public int getTotal() {
        return total;
    }
}
