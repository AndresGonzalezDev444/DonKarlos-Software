package Controlador;

import Modelo.ModeloCocinero;
import Modelo.PedidoPrototipo;
import Modelo.PedidoTemporalPrototipo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Vista.VistaCocineros;
import Vista.VistaMesero;
import java.util.List;

public class ControladorCocinero {
    private VistaCocineros vistaCocinero;
    private VistaMesero vistaMesero;
    private ControlPedidos controlPedidos;
    private DefaultTableModel modeloPedidosListos;
    private ModeloCocinero modeloCocinero;

    public ControladorCocinero(VistaCocineros vistaCocinero, VistaMesero vistaMesero, ModeloCocinero modeloCocinero, ControlPedidos controlPedidos) {
        this.vistaCocinero = vistaCocinero;
        this.vistaMesero = vistaMesero;
        this.modeloCocinero = modeloCocinero;  // <- ESTA ES LA LÍNEA IMPORTANTE
        this.controlPedidos = controlPedidos;
        // Escucha al botón
        vistaCocinero.getBtnPedidoCompletado().addActionListener(e -> {
            botonPedidoCompletado();
            eventosPedidoCompleto();
            vistaCocinero.limpiarDatosVistaCocinero();
            });
    }

    public void setVistaMesero(VistaMesero vistaMesero) {
        this.vistaMesero = vistaMesero;
        this.modeloPedidosListos = vistaMesero.getModeloPedidosListos();
        controlPedidos.setModeloMesero(modeloPedidosListos);
        this.modeloPedidosListos = vistaMesero.getModeloPedidosListos();
         if (vistaMesero != null) {
            this.modeloPedidosListos = vistaMesero.getModeloPedidosListos();
        }
        
        cargarPedidos();
    }

    private void botonPedidoCompletado() {
    JTable tablaPedidos = vistaCocinero.getTablaPedidos();
    int filaSeleccionada = tablaPedidos.getSelectedRow();

    if (filaSeleccionada != -1) {
        int mesa = Integer.parseInt(tablaPedidos.getValueAt(filaSeleccionada, 0).toString());
        String codigo = tablaPedidos.getValueAt(filaSeleccionada, 1).toString();

        boolean eliminado = modeloCocinero.eliminarPedidoTemporal(codigo, mesa);

        if (eliminado) {
            ((DefaultTableModel) tablaPedidos.getModel()).removeRow(filaSeleccionada);
            
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo eliminar el pedido de la base de datos.");
        }
    } else {
        JOptionPane.showMessageDialog(null, "Seleccione un pedido para marcarlo como completado.");
    }

    vistaCocinero.getLblActualizar().addActionListener(e -> cargarPedidos());
}


    public void cargarPedidos() {
        List<PedidoTemporalPrototipo> pedidos = modeloCocinero.obtenerPedidosTemporales();
        System.out.println("Pedidos cargados: " + pedidos.size());
        for (PedidoTemporalPrototipo p : pedidos) {
            System.out.println("Pedido - Mesa: " + p.getNumeroMesa() + ", Código: " + p.getCodigoPedido());
        }
        vistaCocinero.mostrarPedidos(pedidos);
    }
   private void eventosPedidoCompleto(){
       try {
            int numeromesa = Integer.parseInt(vistaCocinero.getTxtNumeroMesa().getText());
            String codigopedido = vistaCocinero.getTxtCodigoPedido().getText();
            String estado = "listo";


            if (modeloCocinero.insertarPedido(numeromesa, codigopedido, estado)) {
                JOptionPane.showMessageDialog(null, "pedido enviado exitosamente.");
             
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo enviar el pedido.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Algo fallo.");
            
        }
   }
}

/*import Modelo.PedidoTemporalPrototipo;
import Modelo.ModeloCocinero;
import Modelo.PedidoPrototipo;
import Vista.VistaCocineros;
import Vista.VistaMesero;

import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ControladorCocinero {

    private VistaCocineros vistaCocinero;
    private ModeloCocinero modeloCocinero;
    private ControlPedidos controlPedidos;
    private VistaMesero vistaMesero;
    private DefaultTableModel modeloPedidosListos;

    public ControladorCocinero(VistaCocineros vistaCocinero, VistaMesero vistaMesero, ModeloCocinero modeloCocinero, ControlPedidos controlPedidos) {
        this.vistaCocinero = vistaCocinero;
        this.modeloCocinero = modeloCocinero;
        this.controlPedidos = controlPedidos;
        this.vistaMesero = vistaMesero;

        // No hacer visible la vistaMesero aquí. Solo se usa para actualizar el modelo.
       
        
        cargarPedidos();

       
        vistaCocinero.getBtnPedidoCompletado().addActionListener(e -> botonPedidoCompletado());
    }

    

    public void setVistaMesero(VistaMesero vistaMesero) {
        this.vistaMesero = vistaMesero;
        
    }

    private void botonPedidoCompletado() {
        JTable tablaPedidos = vistaCocinero.getTablaPedidos();
        int filaSeleccionada = tablaPedidos.getSelectedRow();
        System.out.println("Fila seleccionada: " + filaSeleccionada);

        if (filaSeleccionada != -1) {
            String mesaNumero = tablaPedidos.getValueAt(filaSeleccionada, 0).toString();
            int mesa = Integer.parseInt(mesaNumero);
            String codigo = tablaPedidos.getValueAt(filaSeleccionada, 1).toString();

            System.out.println("Mesa (String): " + mesa);
            System.out.println("Código: " + codigo);

            PedidoPrototipo pedido = new PedidoPrototipo(mesa, codigo);
            System.out.println("Pedido creado - Mesa: " + pedido.getNumeroMesa() + ", Código: " + pedido.getCodigoPedido());

            controlPedidos.enviarPedidoListo(pedido);

            if (modeloPedidosListos != null) {
                modeloPedidosListos.addRow(new Object[]{pedido.getNumeroMesa(), pedido.getCodigoPedido()});
            } else {
                System.err.println("⚠️ El modelo de pedidos listos del mesero es null. ¿Olvidaste llamar setVistaMesero()?");
            }

            ((DefaultTableModel) tablaPedidos.getModel()).removeRow(filaSeleccionada);
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione un pedido para marcarlo como completado.");
        }
    }
}*/
