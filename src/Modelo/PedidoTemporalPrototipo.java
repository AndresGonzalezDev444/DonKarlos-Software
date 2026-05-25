
package Modelo;

import java.util.ArrayList;


public class PedidoTemporalPrototipo {
    private String codigoPedido;
    private int numeroMesa;
    private ArrayList<PedidoTemporalPrototipo> listaPedidos;

    public PedidoTemporalPrototipo(String codigoPedido, int numeroMesa) {
        this.codigoPedido = codigoPedido;
        this.numeroMesa = numeroMesa;
    }

    public String getCodigoPedido() {
        return codigoPedido;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }
    
     public ArrayList<PedidoTemporalPrototipo> obtenerPedidos() {
        return listaPedidos;
    }
}

