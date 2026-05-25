package Vista;

import Controlador.ControlPedidos;
import Modelo.DetallePedidoPrototipo;
import Modelo.PedidoTemporalPrototipo;
import Modelo.ModeloCocinero;
import javax.swing.*;
import java.util.List;
import java.awt.*;
import java.util.Map;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VistaCocineros extends JFrame {
    private CardLayout cardLayout;
    private JPanel panelContenido;
    private JPanel panelPedidosActivos;
    private JButton lblActualizar;
    private JButton btnVer;
    private JTable tablaPlatos;
    private JTextField txtNumeroMesa;
    private JTextField txtCodigoPedido;
    private JButton btnPedidoCompletado;
    private JPanel panelIzquierda;
    
    private ControlPedidos modeloPedidos;

    
    private DefaultTableModel modeloTabla;
    
    private JTable tablaPedidos;
    private DefaultTableModel modeloTablaPedidos;



    public VistaCocineros() {
        setTitle("Vista Cocinero");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Panel superior completo
        JPanel panelSuperior = new JPanel(new BorderLayout());

        // Subpanel superior: JLabel
        JLabel lblBienvenida = new JLabel("Bienvenido Cocinero", SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));
        lblBienvenida.setBorder(new EmptyBorder(5, 10, 0, 10));
        panelSuperior.add(lblBienvenida, BorderLayout.NORTH);

        // Subpanel inferior: Botones
        JButton btnPedidos = new JButton("Pedidos Activos");
        btnPedidos.setMargin(new Insets(6, 0, 6, 0));
        JButton btnHistorial = new JButton("Historial de Pedidos");
        btnHistorial.setMargin(new Insets(6, 0, 6, 0));

        JPanel panelBotones = new JPanel(new FlowLayout());
        panelBotones.add(btnPedidos);
        panelBotones.add(btnHistorial);

        panelSuperior.add(panelBotones, BorderLayout.SOUTH);

        // Panel central con CardLayout
        cardLayout = new CardLayout();
        panelContenido = new JPanel(cardLayout);
        panelContenido.add(crearPanelPedidos(), "pedidos");
        panelContenido.add(crearPanelHistorial(), "historial");

        // Listeners para cambiar de vista
        btnPedidos.addActionListener(e -> cardLayout.show(panelContenido, "pedidos"));
        btnHistorial.addActionListener(e -> cardLayout.show(panelContenido, "historial"));

        // Layout principal
        setLayout(new BorderLayout());
        add(panelSuperior, BorderLayout.NORTH);
        add(panelContenido, BorderLayout.CENTER);

        //setVisible(true);
    }

    private JPanel crearPanelPedidos() {
    JPanel panelPedidos = new JPanel(new BorderLayout());

    // Panel superior de información y campos
    JPanel panelInfo = new JPanel(new FlowLayout(FlowLayout.LEFT));
    JLabel lblTitulo = new JLabel("Pedidos Activos");
    lblTitulo.setFont(new Font("Arial", Font.BOLD, 14));
    panelInfo.add(lblTitulo);

    lblActualizar = new JButton("Actualizar pedidos");
    lblActualizar.setFont(new Font("Arial", Font.BOLD, 14));
    panelInfo.add(lblActualizar);

    JPanel panelCampos = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    panelCampos.add(new JLabel("Mesa:"));
    txtNumeroMesa = new JTextField(5);
    txtNumeroMesa.setEditable(false);
    panelCampos.add(txtNumeroMesa);

    panelCampos.add(new JLabel("Código de Pedido:"));
    txtCodigoPedido = new JTextField(8);
    txtCodigoPedido.setEditable(false);
    panelCampos.add(txtCodigoPedido);

    btnPedidoCompletado = new JButton("PEDIDO COMPLETADO");
    btnPedidoCompletado.setFocusPainted(false);
    btnPedidoCompletado.setBackground(new Color(200, 200, 255));
    btnPedidoCompletado.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnPedidoCompletado.setMargin(new Insets(5, 10, 5, 10));
    panelCampos.add(btnPedidoCompletado);

    panelInfo.add(panelCampos, BorderLayout.EAST);

    // Panel inferior dividido en izquierda y derecha
    JPanel panelInferior = new JPanel(new BorderLayout());

    // Panel izquierdo: tabla de pedidos
    panelIzquierda = new JPanel(new BorderLayout());
    panelIzquierda.setPreferredSize(new Dimension(250, 0));

    modeloTablaPedidos = new DefaultTableModel(new Object[]{"Mesa", "Código Pedido", "Acción"}, 0);
    tablaPedidos = new JTable(modeloTablaPedidos);
    JScrollPane scrollPedidos = new JScrollPane(tablaPedidos);
    panelIzquierda.add(scrollPedidos, BorderLayout.CENTER);
    
    tablaPedidos.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent evt) {
        int row = tablaPedidos.rowAtPoint(evt.getPoint());
        int col = tablaPedidos.columnAtPoint(evt.getPoint());

        // Verifica si hicieron clic en la columna "Acción" (columna 2)
        if (col == 2 && row >= 0) {
            String numeroMesa = tablaPedidos.getValueAt(row, 0).toString();
            String codigoPedido = tablaPedidos.getValueAt(row, 1).toString();

            mostrarDetallePedido(numeroMesa, codigoPedido);

            // Llama al modelo directamente o al controlador
            List<DetallePedidoPrototipo> detalles = ModeloCocinero.obtenerDetallesPorCodigo(codigoPedido);
            mostrarDetalleEnTabla(detalles);
        }
    }
});


    // Panel derecho: tabla de platos
    modeloTabla = new DefaultTableModel(new Object[]{"Nombre del Plato", "Cantidad"}, 0);
    tablaPlatos = new JTable(modeloTabla);

    JScrollPane scrollTabla = new JScrollPane(tablaPlatos);
    JPanel panelDerecha = new JPanel(new BorderLayout());
    panelDerecha.add(scrollTabla, BorderLayout.CENTER);

    panelInferior.add(panelIzquierda, BorderLayout.WEST);
    panelInferior.add(panelDerecha, BorderLayout.CENTER);

    panelPedidos.add(panelInfo, BorderLayout.NORTH);
    panelPedidos.add(panelInferior, BorderLayout.CENTER);

    return panelPedidos;
}

   
    public void mostrarPedidos(List<PedidoTemporalPrototipo> pedidos) {
        modeloTablaPedidos.setRowCount(0); // Limpiar la tabla
    for (PedidoTemporalPrototipo pedido : pedidos) {
        modeloTablaPedidos.addRow(new Object[]{
            pedido.getNumeroMesa(),
            pedido.getCodigoPedido(),
            "Ver"
        });
    }

    }
    //--------limpiar campos de vistacocinero despues de enviar pedido listo
    public void limpiarDatosVistaCocinero() {
        txtCodigoPedido.setText("");
        txtNumeroMesa.setText("");
        
        modeloTabla.setRowCount(0);
    }


    public void mostrarDetallePedido(String numeroMesa, String codigoPedido) {
        txtNumeroMesa.setText(numeroMesa);
        txtCodigoPedido.setText(codigoPedido);
    }
    // Mostrar los detalles en la tabla
    public void mostrarDetalleEnTabla(List<DetallePedidoPrototipo> detalles) {
        modeloTabla.setRowCount(0);
        for (DetallePedidoPrototipo d : detalles) {
            System.out.println("bucle Plato: " + d.getNombre() + ", bucle Cantidad: " + d.getCantidad());
            modeloTabla.addRow(new Object[]{ d.getNombre(), d.getCantidad() });
        }
    }
    public void setModeloPedidos(ControlPedidos controlPedidos) {
        this.modeloPedidos = controlPedidos;
    }

    private JPanel crearPanelHistorial() {
        JPanel panelHistorial = new JPanel();
        panelHistorial.add(new JLabel("Aquí va el historial de pedidos."));
        return panelHistorial;
    }
  
    
    public JButton getLblActualizar() {return lblActualizar; }

    public JButton getBtnVer() {return btnVer; }
    public JButton getBtnPedidoCompletado() {return btnPedidoCompletado; }
    
    public JTable getTablaPedidos(){ return tablaPedidos; }
    public JTextField getTxtNumeroMesa(){ return txtNumeroMesa; }
    public JTextField getTxtCodigoPedido(){ return txtCodigoPedido; }
    
    
}





