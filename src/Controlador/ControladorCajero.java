
package Controlador;

import Modelo.DetalleFactura;
import Vista.VistaCajero;
import Modelo.ModeloCajero;
import Vista.VistaFactura;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorCajero {
    private VistaCajero vistaCajero;
    private ModeloCajero modeloCajero;

    public ControladorCajero(VistaCajero vistaCajero, ModeloCajero modeloCajero) {
        this.vistaCajero = vistaCajero;
        this.modeloCajero = modeloCajero;
        iniciarEventosCajero();
        mostrarPanel("facturas");
        cargarFacturas();
    }

    private void iniciarEventosCajero() {
        vistaCajero.getBtnFacturasPorCobrar().addActionListener(e -> mostrarPanel("facturas"));
        vistaCajero.getBtnVerHistorialDeVentas().addActionListener(e -> mostrarPanel("historial"));
        vistaCajero.getBtnCerrarSesion().addActionListener(e -> vistaCajero.dispose());
        vistaCajero.getCerrar().addActionListener(e -> vistaCajero.dispose());
        vistaCajero.getBtnVerFactura().addActionListener(e -> mostrarFacturaSeleccionada());
        
        System.out.println("Botón presionado");
        vistaCajero.getBtnCerrarPedido().addActionListener((ActionEvent e) -> {
            
            int filaSeleccionada = vistaCajero.getTablaPedidosListos().getSelectedRow();
            
            if (filaSeleccionada != -1) {
                DefaultTableModel modeloPedidosListos = vistaCajero.getTablaDatosDeFactura();
                DefaultTableModel modeloHistorial = vistaCajero.getModeloHistorial();
                
                // Copiar los datos de la fila seleccionada
                Object[] datos = new Object[modeloPedidosListos.getColumnCount()];
                for (int i = 0; i < datos.length; i++) {
                    datos[i] = modeloPedidosListos.getValueAt(filaSeleccionada, i);
                }
                
                // Cambiar estado a "Finalizado"
                datos[datos.length - 1] = "Finalizado";
                
                // Agregar al historial
                modeloHistorial.addRow(datos);
                
                // Eliminar de la tabla de pedidos listos
                modeloPedidosListos.removeRow(filaSeleccionada);
                
            } else {
                JOptionPane.showMessageDialog(null, "Seleccione un pedido para finalizar.");
            }
        });





    }
    private void cargarFacturas() {
        System.out.println("📥 Cargando facturas...");
        modeloCajero.cargarFacturasPendientes(vistaCajero.getTablaPedidosListos());
    }

    private void mostrarPanel(String nombrePanel) {
        vistaCajero.getCardLayoutCajero().show(vistaCajero.getPanelContenido(), nombrePanel);
    }
    //-------------------------------------------------------
    public void mostrarFacturaSeleccionada() {
    int fila = vistaCajero.getTablaPedidosListos().getSelectedRow(); // Asegúrate que ese es el nombre real
    if (fila == -1) {
        JOptionPane.showMessageDialog(null, "Selecciona una factura");
        return;
    }

    // Datos generales de la factura
    String codigo = vistaCajero.getTablaPedidosListos().getValueAt(fila, 2).toString(); // pedido_id
    String nombreCliente = vistaCajero.getTablaPedidosListos().getValueAt(fila, 6).toString();
    String cedula = vistaCajero.getTablaPedidosListos().getValueAt(fila, 3).toString(); // usuario_id
    String mesa = vistaCajero.getTablaPedidosListos().getValueAt(fila, 5).toString(); // mesa_id
    String total = vistaCajero.getTablaPedidosListos().getValueAt(fila, 4).toString();

    // Obtener detalles del pedido desde el modelo
    List<DetalleFactura> lista = modeloCajero.obtenerDetallesFactura(codigo);

    // Convertir a Object[][] para pasar a la vista
    Object[][] detalles = new Object[lista.size()][4];
    for (int i = 0; i < lista.size(); i++) {
        DetalleFactura df = lista.get(i);
        detalles[i][0] = df.getNombrePlato();
        detalles[i][1] = df.getCantidad();
        detalles[i][2] = df.getPrecio();
        detalles[i][3] = df.getSubtotal();
    }

    // Abrir ventana de factura
    new VistaFactura(codigo, nombreCliente, cedula, mesa, total, detalles);
}
    



}
    
 