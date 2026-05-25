
package Vista;

import Controlador.ControlPedidos;
import Modelo.MesaPrototipo;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class VistaCajero extends JFrame  {
    
    private JButton btnFacturasPorCobrar;
    private JButton btnVerHistorialDeVentas;
    private JButton btnVerMesas;
    private JButton btnCerrarSesion;
    private JButton btnRegistrarMesa;
    private JButton btnGuardar;
    private JButton btnEscogerPlatos, btnEmpezarPedido;

    private JPanel panelTop, panelSuperior, panelBotones;
    private JPanel panelSuperiorIzquierdo, panelSuperiorDerecho;
    private JPanel panelCobrarFacturas, panelTomarPedido;
    
    private JTextField txtNumeroMesa, txtIdPedido, txtCedulaCliente2;

    private JLabel nombreMesero;
    
    private JRadioButton rbDisponible;
    private JRadioButton rbOcupada;
    private ButtonGroup grupoEstado;

    private JButton cerrar;
    private CardLayout cardLayoutMeseros;
    private JPanel panelContenido;
    
    private DefaultTableModel modeloTabla;
    private JTable tablaMesas;
    
    public JComboBox<MesaPrototipo> comboMesas;
    public JTable tablaPlatos;
    public JTable tablaPedido;
    public JTextField txtCedulaCliente;
    public JButton btnValidarCliente;
    public JButton btnConfirmarPedido;

    private DefaultTableModel modeloPlatos;
    private DefaultTableModel modeloPedidoTabla;
    private DefaultTableModel tablaDatosDeFactura;
    private JButton btnNuevoPedido;
    private JButton btnBuscar;
    private JButton btnCerrarPedido;
    private JLabel lblTotal;
    private JButton btnEnviarCocina;
    
    private JPanel panelNotificaciones;
    private JTable tablaPedidosListos;
    
    private ControlPedidos modeloPedidosListos;
    private JButton btnActualizarPedidosListos;
    
    private JPopupMenu menuContextual;
    private JMenuItem itemEnServicio;
    private JMenuItem itemEnviarCaja; 

    private CardLayout cardLayoutCajero;
    private JPanel panelHistorial;
    
    private JButton btnVerFactura;
    
    private JTable tablaHistorial;
    private DefaultTableModel modeloHistorial;
    
    

    public VistaCajero() {
        setTitle("ventana Cajero");
        setSize(1200, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);  // Desactiva el cambio de tamaño
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        
        crearGUI();
        craerPanelContenido();   // Crea panelContenido

        add(panelTop, BorderLayout.NORTH);      // Agrega el panel superior
        add(panelContenido, BorderLayout.CENTER); // Agrega el panel central con CardLayout
      
    }
        
    private void crearGUI(){
            // Panel contenedor superior (panelTop)
        panelTop = new JPanel();
        panelTop.setLayout(new BorderLayout());
        
        crearPanelSuperior();   // crea panelSuperior
        crearPanelBotones();
        // Agrega panelSuperior arriba y botones abajo dentro de panelTop
        panelTop.add(panelSuperior, BorderLayout.NORTH);
        panelTop.add(panelBotones, BorderLayout.SOUTH);
    }     
    private void crearPanelSuperior(){
        panelSuperior = new JPanel(); 
        panelSuperior.setLayout(new BorderLayout());
        panelSuperior.setBackground(new Color(240, 240, 240));
        panelSuperior.setPreferredSize(new Dimension(0, 60));
        //add(panelSuperior, BorderLayout.NORTH);
        
        panelSuperiorIzquierdo = new JPanel();
        panelSuperiorIzquierdo.setLayout(new BorderLayout());
        //panelSuperiorIzquierdo.setBackground(Color.LIGHT_GRAY);
        panelSuperiorIzquierdo.setPreferredSize(new Dimension(600, 0));
        panelSuperior.add(panelSuperiorIzquierdo, BorderLayout.WEST);
        
        panelSuperiorDerecho = new JPanel();
        panelSuperiorDerecho.setLayout(new BorderLayout());
        //panelSuperiorDerecho.setBackground(Color.LIGHT_GRAY);
        panelSuperiorDerecho.setPreferredSize(new Dimension(200, 0));
        panelSuperior.add(panelSuperiorDerecho, BorderLayout.EAST);
        
        panelSuperiorIzquierdo.setLayout(new FlowLayout(FlowLayout.CENTER, 0, 10));
        panelSuperiorDerecho.setLayout(new FlowLayout(FlowLayout.RIGHT, 20, 10));
        
        JLabel bienvenido = new JLabel("Bienvenido");
        bienvenido.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 18));
        bienvenido.setBorder(new EmptyBorder(25, 10, 0, 10));
        bienvenido.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperiorIzquierdo.add(bienvenido, BorderLayout.WEST);
        
        nombreMesero = new JLabel("Cajero");nombreMesero.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 18));
        nombreMesero.setBorder(new EmptyBorder(5, 10, 0, 10));
        nombreMesero.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperiorIzquierdo.add(nombreMesero, BorderLayout.EAST);
        
        cerrar = new JButton("CERRAR");
        cerrar.setPreferredSize(new Dimension(100, 30)); // Ancho: 100px, Alto: 40px
        // Quitar bordes visuales
        cerrar.setBorderPainted(false);
        cerrar.setFocusPainted(false);
        panelSuperiorDerecho.add(cerrar, BorderLayout.EAST);
       

                
    }
    private void crearPanelBotones() {
        // Panel de botones (izquierda)
        panelBotones = new JPanel();
        panelBotones.setBackground(new Color(222, 223, 211));
        panelBotones.setPreferredSize(new Dimension(0, 60));
        panelBotones.setLayout(new GridLayout(1, 3)); // Ejemplo con botones verticales

        btnFacturasPorCobrar = new JButton("FACTURAS POR COBRAR");
        btnFacturasPorCobrar.setFocusPainted(false);
        btnFacturasPorCobrar.setBackground(new Color(200, 200, 255));
        btnFacturasPorCobrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnFacturasPorCobrar.setMargin(new Insets(10, 0, 10, 0));  // top, left, bottom, right

        btnVerHistorialDeVentas = new JButton("HISTORIAL DE VENTAS");
        btnVerHistorialDeVentas.setFocusPainted(false);
        btnVerHistorialDeVentas.setBackground(new Color(200, 200, 255));
        btnVerHistorialDeVentas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVerHistorialDeVentas.setMargin(new Insets(10, 0, 10, 0));

        btnCerrarSesion = new JButton("CERRAR");
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBackground(new Color(200, 200, 255));
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCerrarSesion.setMargin(new Insets(10, 0, 10, 0));

        panelBotones.add(btnFacturasPorCobrar);
        panelBotones.add(btnVerHistorialDeVentas);
        panelBotones.add(btnCerrarSesion);
      
    }
    private void craerPanelContenido(){
        cardLayoutCajero = new CardLayout(); // Asignamos al atributo
        panelContenido = new JPanel(cardLayoutCajero);
        panelContenido.setBackground(Color.WHITE);
        panelContenido.setPreferredSize(new Dimension(0, 380));
       

       
       //aqui llamo todos los metodos de los panel que van en el cardlayout 
       crearPanelCobrarFacturas();
       crearPanelHistorialFacturasPagadas();
        
        cardLayoutCajero.show(panelContenido, "facturas"); //para mostrar un panel por defecto
    }
   private void crearPanelCobrarFacturas() {
    panelCobrarFacturas = new JPanel();
    panelTomarPedido = new JPanel();

    panelTomarPedido.setLayout(new BorderLayout());
    panelTomarPedido.setBackground(Color.GREEN);
    panelTomarPedido.setPreferredSize(new Dimension(0, 380));

    panelContenido.add(panelTomarPedido, "facturas");

    String[] columnasListos = {"Nº", "Fecha", "Codigo Pedido", "Id Cliente", "Total", "NºMesa", "Cliente", "Estado"};
    tablaDatosDeFactura = new DefaultTableModel(columnasListos, 0);
    tablaPedidosListos = new JTable(tablaDatosDeFactura);

    JScrollPane scrollListos = new JScrollPane(tablaPedidosListos);
    scrollListos.setPreferredSize(new Dimension(300, 150));
    scrollListos.setBorder(BorderFactory.createTitledBorder("Pedidos Listos"));

    // NUEVO: Botón para ver factura
    btnVerFactura = new JButton("VER FACTURA");
    btnVerFactura.setFocusPainted(false);
    btnVerFactura.setBackground(new Color(180, 220, 180));
    btnVerFactura.setFont(new Font("Segoe UI", Font.BOLD, 14));
    
    btnCerrarPedido = new JButton("Finalizar Pedido");
    btnCerrarPedido.setFocusPainted(false);
    btnCerrarPedido.setBackground(new Color(144, 238, 144)); // verde claro
    btnCerrarPedido.setFont(new Font("Segoe UI", Font.BOLD, 14));

    // Agregar debajo de la tabla
    JPanel panelBotonFinalizar = new JPanel();
    panelBotonFinalizar.add(btnCerrarPedido);
    panelTomarPedido.add(panelBotonFinalizar, BorderLayout.SOUTH);


    // Panel inferior con ambos botones alineados horizontalmente (uno al lado del otro)
JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10)); // espacio entre botones y margen
panelInferior.add(btnVerFactura);
panelInferior.add(btnCerrarPedido);

// Agregar componentes
panelTomarPedido.add(scrollListos, BorderLayout.CENTER);
panelTomarPedido.add(panelInferior, BorderLayout.SOUTH);

}
   private void crearPanelHistorialFacturasPagadas() {
    // Crear e inicializar el panel
    panelHistorial = new JPanel(new BorderLayout());
    panelHistorial.setBorder(BorderFactory.createTitledBorder("Historial de Facturas Pagadas"));

    // Encabezados de la tabla
    String[] columnas = {"Nº", "Fecha", "Codigo Pedido", "Id Cliente", "Total", "NºMesa", "Cliente", "Estado"};
    modeloHistorial = new DefaultTableModel(columnas, 0);
    tablaHistorial = new JTable(modeloHistorial);

    // ScrollPane para hacer la tabla desplazable
    JScrollPane scrollPane = new JScrollPane(tablaHistorial);
    scrollPane.setPreferredSize(new Dimension(800, 300));

    // Agregar la tabla al panel
    panelHistorial.add(scrollPane, BorderLayout.CENTER);

    // Agregar el panel al contenedor principal con CardLayout (si usas panelContenido)
    panelContenido.add(panelHistorial, "historial");
}
  

   public JButton getCerrar() {return cerrar; }
   public JButton getBtnFacturasPorCobrar(){return btnFacturasPorCobrar; }
   public JButton getBtnVerHistorialDeVentas(){return btnVerHistorialDeVentas; }
   public JPanel getPanelContenido() {return panelContenido; }
   public CardLayout getCardLayoutCajero() {return cardLayoutCajero; }
   public JTable getTablaPedidosListos() {return tablaPedidosListos; }
   public JButton getBtnCerrarSesion() {return btnCerrarSesion; }
   public JButton getBtnVerFactura() { return btnVerFactura; }
   public JButton getBtnCerrarPedido() {return btnCerrarPedido; }
   public DefaultTableModel getModeloHistorial() {return modeloHistorial; }
   public DefaultTableModel getTablaDatosDeFactura() {return tablaDatosDeFactura; }




}