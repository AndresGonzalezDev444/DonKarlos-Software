package Controlador;

import Modelo.*;
import Vista.VistaMesero;
import Vista.VistaCocineros;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class ControladorMesero {

    private VistaMesero vistaMesero;
    private ModeloMesa modeloMesa;
    private ModeloPedido modeloPedido;
    private ModeloCocinero modeloCocinero;
    private VistaCocineros vistaCocinero;
    private ModeloMesero modeloMesero;
    private int idMesero;
    private ControlPedidos controlPedidos;

    public ControladorMesero(VistaMesero vistaMesero, int idMesero, ControlPedidos controlPedidos) {
        this.vistaMesero = vistaMesero;
        this.idMesero = idMesero;
        this.controlPedidos = controlPedidos;

        this.modeloMesa = new ModeloMesa();
        this.modeloPedido = new ModeloPedido();
        this.modeloCocinero = new ModeloCocinero();
        this.modeloMesero = new ModeloMesero();
        this.vistaCocinero = new VistaCocineros();

        // Vincular modelo de pedidos listos
        DefaultTableModel modeloListos = vistaMesero.getModeloPedidosListos();
        controlPedidos.setModeloMesero(modeloListos);

        // Inicializar eventos
        initListeners();
    }

    private void initListeners() {
        vistaMesero.getBtnCerrarSesion().addActionListener(e -> vistaMesero.dispose());
        vistaMesero.getBtnVerMesas().addActionListener(e -> mostrarPanelMesas("mesas"));
        vistaMesero.getBtnRegistrarMesa().addActionListener(e -> mostrarPanelMesas("registrarMesas"));
        vistaMesero.getBtnGuardar().addActionListener(e -> registrarMesa());
        vistaMesero.getBtnTomarPedido().addActionListener(e -> mostrarPanelMesas("tomarPedido"));
        vistaMesero.getBtnNuevoPedido().addActionListener(e -> iniciarNuevoPedido());
        vistaMesero.getBtnEnviarCocina().addActionListener(e -> {
            enviarPedidoACocina();
            vistaMesero.limpiarPanelDatosDerecha();
        });
        vistaMesero.getBtnActualizarPedidosListos().addActionListener(e -> cargarPedidosListos());

        vistaMesero.getComboMesas().addItemListener(e -> {
            if (e.getStateChange() == ItemEvent.SELECTED) {
                MesaPrototipo mesa = (MesaPrototipo) e.getItem();
                System.out.println("Seleccion: Mesa " + mesa.getNumero() + " - " + mesa.getEstado());
            }
        });
        vistaMesero.getComboMesas().setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value,
                                                          int index, boolean isSelected, boolean cellHasFocus) {
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof MesaPrototipo mesa) {
                    label.setText("Mesa " + mesa.getNumero());
                    label.setForeground(mesa.getEstado().equalsIgnoreCase("disponible")
                            ? Color.GREEN.darker()
                            : mesa.getEstado().equalsIgnoreCase("ocupado") ? Color.RED : Color.BLACK);
                }
                return label;
            }
        });

        // Doble clic para eliminar ítem del pedido actual (pedido que se esta haciendo)
        vistaMesero.getTablaPedido().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {  
                    JTable tabla = vistaMesero.getTablaPedido();
                    int fila = tabla.getSelectedRow();
                    if (fila != -1) {
                        int opcion = JOptionPane.showConfirmDialog(
                                null, "¿Eliminar este ítem del pedido?", "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
                        if (opcion == JOptionPane.YES_OPTION) {
                            ((DefaultTableModel) tabla.getModel()).removeRow(fila);
                        }
                    }
                }
            }
        });
        //------------------------------------------------------------------------------
       vistaMesero.getTablaPedidosListos().addMouseListener(new MouseAdapter() {
    @Override
    public void mousePressed(MouseEvent e) {
        mostrarMenuSiNecesario(e);
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        mostrarMenuSiNecesario(e);
    }

    private void mostrarMenuSiNecesario(MouseEvent e) {
        if (e.isPopupTrigger() && e.getComponent() instanceof JTable) {
            JTable table = (JTable) e.getComponent();
            int fila = table.rowAtPoint(e.getPoint());

            if (fila >= 0 && fila < table.getRowCount()) {
                table.setRowSelectionInterval(fila, fila);
            } else {
                table.clearSelection();
            }

            vistaMesero.getmenuContextual().show(table, e.getX(), e.getY());
        }
    }
});
       //------------------------------------------------------------------------------
    //evento que cambia de estado el pedido de listo a en servicio
    vistaMesero.getItemEnServicio().addActionListener(e -> {
        int fila = vistaMesero.getTablaPedidosListos().getSelectedRow();
        if (fila != -1) {
            String codigoDePedido = vistaMesero.getTablaPedidosListos().getValueAt(fila, 1).toString();
            vistaMesero.getTablaPedidosListos().setValueAt("En servicio", fila, 2); // columna estado
            modeloMesero.actualizarEstadoPedido(codigoDePedido, "En servicio"); // guardar estado en BD
            System.out.println("no aparecen opciones");
        }
    });
    //----------------------GENERAR FACTURA---------------------------------------
    //evento que envia la factira a caja despues de que el mesero lo decide
    vistaMesero.getItemEnviarCaja().addActionListener(e -> {
    String cedulaCliente = vistaMesero.getTxtCedulaCliente2();
    String nombreCliente;

    //--------total----------
    String textoTotal = vistaMesero.getLblTotal().getText().replaceAll("[^\\d]", "");
    int total = 0;
    try {
        if (!textoTotal.isEmpty()) {
            total = Integer.parseInt(textoTotal);
        }
    } catch (NumberFormatException ex) {
        JOptionPane.showMessageDialog(null, "Total inválido. Se usará 0.");
    }
    //-----------------------

    if (cedulaCliente == null || cedulaCliente.trim().isEmpty()) {
        cedulaCliente = "0000000000";
        nombreCliente = "Consumidor final";
    } else {
        try {
            int cedulaInt = Integer.parseInt(cedulaCliente);
            String nombreObtenido = modeloMesero.obtenerNombrePorCedula(cedulaInt);
            nombreCliente = (nombreObtenido != null && !nombreObtenido.trim().isEmpty()) ? nombreObtenido : "No registra nombre";
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Cédula inválida. Se usará consumidor final.");
            cedulaCliente = "0000000000";
            nombreCliente = "Consumidor final";
        }
    }

    int fila = vistaMesero.getTablaPedidosListos().getSelectedRow();
    if (fila != -1) {
        int mesa = Integer.parseInt(vistaMesero.getTablaPedidosListos().getValueAt(fila, 0).toString());
        String pedido = vistaMesero.getTablaPedidosListos().getValueAt(fila, 1).toString();
        String estado = vistaMesero.getTablaPedidosListos().getValueAt(fila, 2).toString();

        // Crear la factura
        FacturaPrototipo factura = new FacturaPrototipo();
        factura.setCodigoPedido(pedido);
        factura.setMesa(mesa);
        factura.setNombreCliente(nombreCliente);
        factura.setTotal(total);
        factura.setEstado("Facturado"); // o "Caja"
        int cedulaInt;
        try {
            cedulaInt = Integer.parseInt(cedulaCliente);
        } catch (NumberFormatException ex) {
            cedulaInt = 0;
        }
        factura.setCedulaId(cedulaInt);

        // Registrar la factura
        modeloMesero.registrarFactura(factura);

        // Cambiar el estado del pedido
        boolean actualizado = modeloMesero.actualizarEstadoPedidoCompleto(pedido, "Facturado");

        if (actualizado) {
            JOptionPane.showMessageDialog(null, "Pedido enviado a caja correctamente.");
            cargarPedidosListos(); // actualiza la tabla sin el pedido
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo actualizar el estado del pedido.");
        }
    } else {
        JOptionPane.showMessageDialog(null, "Selecciona un pedido primero.");
    }
});

      }

    private void mostrarPanelMesas(String panel) {
        vistaMesero.getCardLayoutMeseros().show(vistaMesero.getPanelContenido(), panel);
        cargarMesasEnTabla();
        llenarComboMesas();
    }

    private void cargarMesasEnTabla() {
        DefaultTableModel model = (DefaultTableModel) vistaMesero.getTablaMesas().getModel();
        model.setRowCount(0);
        for (MesaPrototipo m : modeloMesa.obtenerTodasLasMesas())
            model.addRow(new Object[]{m.getNumero(), m.getEstado()});
    }

    private void llenarComboMesas() {
        JComboBox<MesaPrototipo> combo = vistaMesero.getComboMesas();
        combo.removeAllItems();
        for (MesaPrototipo m : modeloMesa.obtenerTodasLasMesas())
            combo.addItem(m);
    }

    private void registrarMesa() {
        try {
            int numero = Integer.parseInt(vistaMesero.getTxtNumeroMesa().getText());
            String estado = vistaMesero.getEstadoSeleccionado();
            if (estado == null) throw new IllegalArgumentException("Estado no seleccionado");
            if (modeloMesa.registrarMesa(numero, estado)) {
                JOptionPane.showMessageDialog(null, "Mesa registrada");
                vistaMesero.limpiarFormularioMesa();
                mostrarPanelMesas("mesas");
            } else JOptionPane.showMessageDialog(null, "Error al registrar mesa");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Número inválido");
        }
    }

    private void iniciarNuevoPedido() {
        MesaPrototipo mesa = (MesaPrototipo) vistaMesero.getComboMesas().getSelectedItem();
        String textoTotal = vistaMesero.getLblTotal().getText(); // Ej: "Total: $12.000"

        // Eliminar todo excepto los números (esto elimina "Total: $" y deja solo "12000")
        String totalStr = textoTotal.replaceAll("[^\\d]", "");

        // Validar y convertir a entero
        int total;
        try {
            total = Integer.parseInt(totalStr);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Total inválido: " + totalStr);
            return; // Detiene la ejecución si el valor no es válido
        }
        if (mesa == null || mesa.getEstado().equalsIgnoreCase("ocupado")) {
            JOptionPane.showMessageDialog(null, mesa == null ? "Selecciona mesa" : "Mesa ocupada");
            return;
        }
        if (modeloMesa.actualizarEstadoMesa(mesa.getNumero(), "ocupado")) {
            mesa.setEstado("ocupado");
            vistaMesero.getComboMesas().repaint();

            String codigo = modeloPedido.generarCodigoPedido();
            String res = modeloPedido.crearPedidoTemporal(mesa.getNumero(), codigo, total);
            if (res != null) {
                SesionPedido.setCodigoPedidoActual(codigo);
                vistaMesero.getTxtIdPedido().setText(codigo);
                JOptionPane.showMessageDialog(null, "Pedido iniciado: " + codigo);
            } else {
                JOptionPane.showMessageDialog(null, "Error al iniciar pedido");
            }
        }
    }
    
    private void enviarPedidoACocina() {
    String codigo = SesionPedido.getCodigoPedidoActual();
    MesaPrototipo mesa = (MesaPrototipo) vistaMesero.getComboMesas().getSelectedItem();

    if (codigo == null || mesa == null) {
        JOptionPane.showMessageDialog(null, "Inicia un pedido primero");
        return;
    }

    // Obtener y limpiar el total desde la vista
    String textoTotal = vistaMesero.getLblTotal().getText().replaceAll("[^\\d]", "");
    int total = 0;

    try {
        if (!textoTotal.isEmpty()) {
            total = Integer.parseInt(textoTotal);
        }
    } catch (NumberFormatException e) {
        // No hacer nada; total se queda en 0
    }

    // Verificar si ya existe el pedido temporal, si no, lo creamos
    boolean existe = modeloPedido.existePedidoTemporal(codigo);
        System.out.println("¿Existe el pedido temporal? " + existe);

        if (!existe) {
            String resultado = modeloPedido.crearPedidoTemporal(mesa.getNumero(), codigo, total);
            if (resultado == null) {
                JOptionPane.showMessageDialog(null, "No se pudo crear el pedido temporal");
                return;
            }
        }


    // Actualizar el total del pedido en la tabla pedidotemporal
    boolean actualizado = modeloPedido.actualizarTotalPedidoTemporal(codigo, total);
    if (!actualizado) {
        JOptionPane.showMessageDialog(null, "No se pudo actualizar el total del pedido");
        return;
    }

    // Obtener los datos del cliente
    String cedulaCliente = vistaMesero.getTxtCedulaCliente2();
    String nombreCliente;
    int cedulaInt;

    if (cedulaCliente == null || cedulaCliente.trim().isEmpty()) {
        cedulaCliente = "0000000000";
        nombreCliente = "Consumidor final";
        cedulaInt = 0;
    } else {
        try {
            cedulaInt = Integer.parseInt(cedulaCliente);
            String nombreObtenido = modeloMesero.obtenerNombrePorCedula(cedulaInt);
            nombreCliente = (nombreObtenido != null && !nombreObtenido.trim().isEmpty()) ? nombreObtenido : "No registra nombre";
        } catch (NumberFormatException ex) {
            cedulaCliente = "0000000000";
            nombreCliente = "Consumidor final";
            cedulaInt = 0;
        }
    }

    // Crear y guardar factura
    FacturaPrototipo factura = new FacturaPrototipo();
    factura.setCodigoPedido(codigo);
    factura.setMesa(mesa.getNumero());
    factura.setNombreCliente(nombreCliente);
    factura.setTotal(total);
    factura.setEstado("Pendiente");
    factura.setCedulaId(cedulaInt);

    modeloMesero.registrarFactura(factura);

    // Mostrar en cocina
    JOptionPane.showMessageDialog(null, "Pedido enviado a cocina: " + codigo);
    vistaMesero.getTxtIdPedido().setText(codigo);

    List<PedidoTemporalPrototipo> pedidos = modeloCocinero.obtenerPedidosTemporales();
    vistaCocinero.mostrarPedidos(pedidos);
}
    

    /*private void enviarPedidoACocina() {
        String codigo = SesionPedido.getCodigoPedidoActual();
        MesaPrototipo mesa = (MesaPrototipo) vistaMesero.getComboMesas().getSelectedItem();
        
        if (codigo == null || mesa == null) {
            JOptionPane.showMessageDialog(null, "Inicia un pedido primero");
            return;
        }

        // Aquí ya no se crea el pedido temporal
        JOptionPane.showMessageDialog(null, "Pedido enviado: " + codigo);
        vistaMesero.getTxtIdPedido().setText(codigo);

        List<PedidoTemporalPrototipo> pedidos = modeloCocinero.obtenerPedidosTemporales();
        vistaCocinero.mostrarPedidos(pedidos);
    }*/

    /*private void enviarPedidoACocina() {
        String codigo = SesionPedido.getCodigoPedidoActual();
        MesaPrototipo mesa = (MesaPrototipo) vistaMesero.getComboMesas().getSelectedItem();
       // Obtener el texto del JLabel
       
        
        if (codigo == null || mesa == null) {
            JOptionPane.showMessageDialog(null, "Inicia un pedido primero");
            return;
        }
        String nuevo = modeloPedido.crearPedidoTemporal(mesa.getNumero(), codigo);
        if (nuevo != null && !nuevo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pedido enviado: " + nuevo);
            vistaMesero.getTxtIdPedido().setText(nuevo);

            List<PedidoTemporalPrototipo> pedidos = modeloCocinero.obtenerPedidosTemporales();
            vistaCocinero.mostrarPedidos(pedidos);
        } else {
            JOptionPane.showMessageDialog(null, "Error al enviar a cocina");
        }
    }*/
    
    public void cargarPedidosListos() {
        DefaultTableModel model = vistaMesero.getModeloPedidosListos();
        model.setRowCount(0);
        List<Object[]> listos = modeloMesero.obtenerPedidosListos();
        for (Object[] f : listos) model.addRow(f);
        
    }
    
}


