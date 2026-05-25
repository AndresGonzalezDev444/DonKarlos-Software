
package Controlador;

import Modelo.PedidoPrototipo;
import javax.swing.table.DefaultTableModel;

public class ControlPedidos {
    private DefaultTableModel modeloMesero;

    public void setModeloMesero(DefaultTableModel modeloMesero) {
        this.modeloMesero = modeloMesero;
    }

    public void enviarPedidoListo(PedidoPrototipo pedido) {
        if (modeloMesero != null) {
            modeloMesero.addRow(new Object[]{
                pedido.getNumeroMesa(), 
                pedido.getCodigoPedido()
            });
        } else {
            System.err.println("Modelo del mesero es NULL (modeloMesero no está seteado)");
        }
    }
}


