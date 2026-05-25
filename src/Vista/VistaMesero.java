
package Vista;

import Controlador.ControlPedidos;
import Modelo.MesaPrototipo;
//import Modelo.PlatoPrototipo;
import Modelo.ModeloRegistrarPlato;
import Modelo.SesionPedido;
import Modelo.ModeloPedido;
import Modelo.PlatoPrototipo;
import javax.swing.*;
import java.awt.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import javax.swing.table.*;

public class VistaMesero extends JFrame {

    private JButton btnTomarPedido;
    private JButton btnVerPedidos;
    private JButton btnVerMesas;
    private JButton btnCerrarSesion;
    private JButton btnRegistrarMesa;
    private JButton btnGuardar;
    private JButton btnEscogerPlatos, btnEmpezarPedido;

    private JPanel panelTop, panelSuperior, panelBotones;
    private JPanel panelSuperiorIzquierdo, panelSuperiorDerecho;
    private JPanel panelMesas, panelRegistrarMesa, panelTomarPedido;
    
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
    private DefaultTableModel tabalaModeloPedidosListos;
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



    public VistaMesero() {
        setTitle("Menú Mesero");
        setSize(1200, 650);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);  // Desactiva el cambio de tamaño
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        
        
        crearGUI();
        inicializarMenuContextual();
        craerPanelContenido();   // Crea panelContenido
        

        add(panelTop, BorderLayout.NORTH);      // Agrega el panel superior
        add(panelContenido, BorderLayout.CENTER); // Agrega el panel central con CardLayout
        
        //setVisible(true);
    }
        
    private void crearGUI(){
            // Panel contenedor superior (panelTop)
        panelTop = new JPanel();
        panelTop.setLayout(new BorderLayout());
        
        crearPanelSuperior();   // crea panelSuperior
        crearPanelBotones();
        //crearPanelRegistrarMesa();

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
        bienvenido.setBorder(new EmptyBorder(5, 10, 0, 10));
        bienvenido.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperiorIzquierdo.add(bienvenido, BorderLayout.WEST);
        
        nombreMesero = new JLabel("Mesero");nombreMesero.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 18));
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
        panelBotones.setLayout(new GridLayout(1, 5)); // Ejemplo con botones verticales

        btnTomarPedido = new JButton("TOMAR PEDIDO");
        btnTomarPedido.setFocusPainted(false);
        btnTomarPedido.setBackground(new Color(200, 200, 255));
        btnTomarPedido.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnTomarPedido.setMargin(new Insets(10, 0, 10, 0));  // top, left, bottom, right

        btnVerPedidos = new JButton("VER PEDIDOS");
        btnVerPedidos.setFocusPainted(false);
        btnVerPedidos.setBackground(new Color(200, 200, 255));
        btnVerPedidos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVerPedidos.setMargin(new Insets(10, 0, 10, 0));

        btnVerMesas = new JButton("VER MESAS");
        btnVerMesas.setFocusPainted(false);
        btnVerMesas.setBackground(new Color(200, 200, 255));
        btnVerMesas.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVerMesas.setMargin(new Insets(10, 0, 10, 0));

        btnCerrarSesion = new JButton("CERRAR");
        btnCerrarSesion.setFocusPainted(false);
        btnCerrarSesion.setBackground(new Color(200, 200, 255));
        btnCerrarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCerrarSesion.setMargin(new Insets(10, 0, 10, 0));

        panelBotones.add(btnTomarPedido);
        panelBotones.add(btnVerPedidos);
        panelBotones.add(btnVerMesas);
        panelBotones.add(btnCerrarSesion);
      
    }
    private void craerPanelContenido(){
        cardLayoutMeseros = new CardLayout(); // Asignamos al atributo
        panelContenido = new JPanel(cardLayoutMeseros);
        panelContenido.setBackground(Color.WHITE);
        panelContenido.setPreferredSize(new Dimension(0, 380));
       

       
       //aqui llamo todos los metodos de los panel que van en el cardlayout 
       crearPanelMesas();
       crearPanelRegistrarMesa();
       crearPanelTomarPedido();
        
        cardLayoutMeseros.show(panelContenido, "mesas"); //para mostrar un panel por defecto
    }
    //------------------------------------------------------------------------------------------
    private void crearPanelMesas() {
        panelMesas = new JPanel();
        panelMesas.setLayout(new BorderLayout());
        panelMesas.setBackground(Color.GREEN);
        panelMesas.setPreferredSize(new Dimension(0, 380));
        panelMesas.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20));
        panelContenido.add(panelMesas, "mesas");

        JPanel panelBotonesCrud = new JPanel();
        panelBotonesCrud.setBackground(new Color(222, 223, 211));
        panelBotonesCrud.setPreferredSize(new Dimension(0, 60));
        panelBotonesCrud.setLayout(new GridLayout(1, 1));

        btnRegistrarMesa = new JButton("Registrar Mesa");
        
        panelBotonesCrud.add(btnRegistrarMesa);
       
        panelMesas.add(panelBotonesCrud, BorderLayout.NORTH);

        // === Crear modelo y tabla ===
        modeloTabla = new DefaultTableModel();
        modeloTabla.addColumn("Número de Mesa");
        modeloTabla.addColumn("Estado");

        tablaMesas = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaMesas);
        scrollPane.setPreferredSize(new Dimension(400, 250));

        panelMesas.add(scrollPane, BorderLayout.CENTER);

    }
    public void actualizarTablaMesas(List<MesaPrototipo> listaMesas) {
        modeloTabla.setRowCount(0); // Limpia la tabla
        for (MesaPrototipo m : listaMesas) {
            modeloTabla.addRow(new Object[]{m.getNumero(), m.getEstado()});
        }
    }
//--------------------------------------------------------------------------------------
    private void crearPanelRegistrarMesa(){
        panelRegistrarMesa = new JPanel();
        panelRegistrarMesa.setLayout(new BorderLayout());
        panelRegistrarMesa.setBackground(Color.GREEN);
        //panelUsuarios.add(new JLabel("Aquí va el CRUD de usuarios"));
        panelRegistrarMesa.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelRegistrarMesa, "registrarMesas");
        
        // Panel del formulario
        JPanel panelFormulario = new JPanel(new GridLayout(5, 3, 20, 20)); // 4 filas
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40)); // Margen

        JLabel lblNumeroMesa = new JLabel("Número de Mesa:");
        lblNumeroMesa.setFont(new Font("Arial", Font.PLAIN, 16));
        txtNumeroMesa = new JTextField();
        txtNumeroMesa.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 16));

        // Radio buttons para el estado
        rbDisponible = new JRadioButton("Disponible");
        rbDisponible.setFont(new Font("Arial", Font.PLAIN, 16));
        rbOcupada = new JRadioButton("Ocupada");
        rbOcupada.setFont(new Font("Arial", Font.PLAIN, 16));

        grupoEstado = new ButtonGroup();
        grupoEstado.add(rbDisponible);
        grupoEstado.add(rbOcupada);
        rbDisponible.setSelected(true); // Marcar "Disponible" por defecto

        // Panel para agrupar los radio buttons horizontalmente
        JPanel panelEstado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelEstado.add(rbDisponible);
        panelEstado.add(rbOcupada);

        btnGuardar = new JButton("Guardar Mesa");
        btnGuardar.setFont(new Font("Arial", Font.PLAIN, 18));

        // Agregar al formulario
        panelFormulario.add(lblNumeroMesa);
        panelFormulario.add(txtNumeroMesa);

        panelFormulario.add(lblEstado);
        panelFormulario.add(panelEstado);

        panelFormulario.add(new JLabel()); // espacio
        panelFormulario.add(btnGuardar);

        panelRegistrarMesa.add(panelFormulario, BorderLayout.CENTER);
    }
    public void limpiarFormularioMesa() {
        txtNumeroMesa.setText("");
        grupoEstado.clearSelection(); // Esto deselecciona los radio buttons
    }
    //-------------------------------------------------------------------------------------------------
   private void crearPanelTomarPedido() {
    panelTomarPedido = new JPanel();
    panelTomarPedido.setLayout(new BorderLayout());
    panelTomarPedido.setBackground(Color.GREEN);
    panelTomarPedido.setPreferredSize(new Dimension(0, 380));
    panelContenido.add(panelTomarPedido, "tomarPedido");

    // -------------------- PANEL SUPERIOR -----------------------------
    JPanel panelSuperiorTP = new JPanel(new GridLayout(1, 6, 10, 0)); // 1 fila, 6 columnas, espacios horizontales

    String[] opcionesBusqueda = {"Buscar por Mesa", "Buscar por ID Pedido"};
    JComboBox<String> comboBusqueda = new JComboBox<>(opcionesBusqueda);
    JTextField txtBusqueda = new JTextField();
    btnBuscar = new JButton("Buscar");
    btnNuevoPedido = new JButton("Nuevo Pedido");
    //btnEmpezarPedido = new JButton("Empezar pedido");
    btnCerrarPedido = new JButton("Cerrar Pedido");

    panelSuperiorTP.add(comboBusqueda);
    panelSuperiorTP.add(txtBusqueda);
    panelSuperiorTP.add(btnBuscar);
    panelSuperiorTP.add(btnNuevoPedido);
    //panelSuperiorTP.add(btnEmpezarPedido);
    panelSuperiorTP.add(btnCerrarPedido);
    panelSuperiorTP.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

    // -------------------- PANEL DATOS PEDIDO -----------------------------
    // Panel botones de categoría (alineados en X - horizontal)
    JPanel panelCategorias = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
    String[] categorias = {"Chuletas", "Asados", "Asados", "Bebidas"};
    for (String cat : categorias) {
        JButton btnCat = new JButton(cat);
        panelCategorias.add(btnCat);
    }

    // Panel de datos alineado a la derecha
    JPanel panelDatosDerecha = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
    comboMesas = new JComboBox<>();
    txtCedulaCliente2 = new JTextField(10);
    txtIdPedido = new JTextField(8);
    txtIdPedido.setEditable(false);
    btnEnviarCocina = new JButton("Enviar a Cocina");

    panelDatosDerecha.add(new JLabel("Mesa:"));
    panelDatosDerecha.add(comboMesas);
    panelDatosDerecha.add(new JLabel("Cédula Cliente:"));
    
    panelDatosDerecha.add(txtCedulaCliente2);
    panelDatosDerecha.add(new JLabel("ID Pedido:"));
    panelDatosDerecha.add(txtIdPedido);
    panelDatosDerecha.add(btnEnviarCocina);

    // Panel principal horizontal: botones a la izquierda, datos a la derecha
    JPanel panelDatosPedido = new JPanel(new BorderLayout());
    panelDatosPedido.add(panelCategorias, BorderLayout.WEST);
    panelDatosPedido.add(panelDatosDerecha, BorderLayout.CENTER);
    panelDatosPedido.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));

    // -------------------- CONTENEDOR SUPERIOR -----------------------------
    JPanel panelSuperiorContenedor = new JPanel();
    panelSuperiorContenedor.setLayout(new BoxLayout(panelSuperiorContenedor, BoxLayout.Y_AXIS));
    panelSuperiorContenedor.add(panelSuperiorTP);
    panelSuperiorContenedor.add(panelDatosPedido);
    panelTomarPedido.add(panelSuperiorContenedor, BorderLayout.NORTH); // OK

    // -------------------- TARJETAS DE PLATOS CON CATEGORÍAS -----------------------------

    // Panel tarjetas + categorías
    JPanel panelTarjetas = new JPanel();
    panelTarjetas.setLayout(new BoxLayout(panelTarjetas, BoxLayout.Y_AXIS));
    panelTarjetas.setBackground(Color.WHITE);

    // Agregar categorías arriba
    //panelTarjetas.add(panelCategorias);

    // Obtener platos y mostrar como tarjetas
    List<PlatoPrototipo> platos = ModeloRegistrarPlato.obtenerTodosLosPlatos();
for (PlatoPrototipo plato : platos) {
    VistaTarjetaPlatosDelMenu tarjeta = new VistaTarjetaPlatosDelMenu(plato);
    tarjeta.setAlignmentX(Component.LEFT_ALIGNMENT);

    // 🎯 Aquí agregas el listener para cuando hagan clic en "Agregar"
    tarjeta.addAgregarListener(p -> {
    String codigoPedido = SesionPedido.getCodigoPedidoActual();

    if (codigoPedido == null || codigoPedido.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Debe iniciar un pedido antes de agregar platos.");
        return;
    }

    int filaExistente = -1;
    for (int i = 0; i < modeloPedidoTabla.getRowCount(); i++) {
        String nombreEnTabla = modeloPedidoTabla.getValueAt(i, 0).toString();
        if (nombreEnTabla.equals(p.getNombrePlato())) {
            filaExistente = i;
            break;
        }
    }

    if (filaExistente != -1) {
        int cantidadActual = Integer.parseInt(modeloPedidoTabla.getValueAt(filaExistente, 2).toString());
        cantidadActual++;
        modeloPedidoTabla.setValueAt(cantidadActual, filaExistente, 2);
    } else {
        modeloPedidoTabla.addRow(new Object[]{
            p.getNombrePlato(),
            p.getPrecio(),
            1,
        });
    }

    ModeloPedido.agregarPlatoAPedidoTemporal(codigoPedido, p.getId(), 1);

    double total = 0;
    for (int i = 0; i < modeloPedidoTabla.getRowCount(); i++) {
        double precio = Double.parseDouble(modeloPedidoTabla.getValueAt(i, 1).toString());
        int cantidad = Integer.parseInt(modeloPedidoTabla.getValueAt(i, 2).toString());
        total += precio * cantidad;
    }

    getLblTotal().setText("Total: $" + String.format("%.2f", total));
});

    // (Opcional) Si tienes botón de eliminar en la tarjeta
    tarjeta.addEliminarListener(p -> {
        // Código para eliminar si deseas
    });

    panelTarjetas.add(tarjeta);
    panelTarjetas.add(Box.createVerticalStrut(10));
}
    // Scroll para tarjetas
    JScrollPane scrollTarjetas = new JScrollPane(panelTarjetas);
    scrollTarjetas.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
    scrollTarjetas.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
    scrollTarjetas.setBorder(BorderFactory.createTitledBorder("Platos disponibles"));

    // -------------------- PANEL DERECHO: TABLA Y TOTAL -----------------------------

    // Tabla de pedido actual
    String[] columnas = {"Nombre", "Precio", "Cantidad"};
    modeloPedidoTabla = new DefaultTableModel(columnas, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    tablaPedido = new JTable(modeloPedidoTabla);
    JScrollPane scrollPedido = new JScrollPane(tablaPedido);
    scrollPedido.setPreferredSize(new Dimension(300, 150)); // Reducir altura
    scrollPedido.setBorder(BorderFactory.createTitledBorder("Pedido Actual"));

    // Panel con total
    lblTotal = new JLabel("Total: $0.00");
    lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
    // Botón para actualizar
    btnActualizarPedidosListos = new JButton("Actualizar Pedidos Listos");

    // Panel horizontal para el botón y el total
    JPanel panelBotonYTotal = new JPanel(new BorderLayout());
    panelBotonYTotal.add(btnActualizarPedidosListos, BorderLayout.WEST);
    panelBotonYTotal.add(lblTotal, BorderLayout.EAST);
    panelBotonYTotal.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 20)); // top, left, bottom, right
    panelBotonYTotal.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40)); // altura más bajita


    // Panel con acciones
    JPanel panelAcciones = new JPanel();
    panelAcciones.setLayout(new BoxLayout(panelAcciones, BoxLayout.Y_AXIS));
    panelAcciones.add(Box.createVerticalStrut(5)); // Espacio superior reducido
    panelAcciones.add(panelBotonYTotal);
    panelAcciones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50)); // más bajito



    // Tabla de pedidos listos
    String[] columnasListos = {"Mesa", "Código Pedido", "estado"};
        tabalaModeloPedidosListos = new DefaultTableModel(columnasListos, 0);

    tablaPedidosListos = new JTable(tabalaModeloPedidosListos);
    
    JScrollPane scrollListos = new JScrollPane(tablaPedidosListos);
    scrollListos.setPreferredSize(new Dimension(300, 150)); // Tamaño apropiado
    scrollListos.setBorder(BorderFactory.createTitledBorder("Pedidos Listos"));

    // Panel derecho
    JPanel panelDerecho = new JPanel();
    panelDerecho.setLayout(new BoxLayout(panelDerecho, BoxLayout.Y_AXIS));
    panelDerecho.add(scrollPedido);
    panelDerecho.add(panelAcciones);
    panelDerecho.add(Box.createVerticalStrut(10));
    panelDerecho.add(scrollListos); // Agregar la nueva tabla

    // -------------------- PANEL CENTRAL: TARJETAS + TABLA -----------------------------

    JPanel panelCentral = new JPanel(new GridLayout(1, 2));
    panelCentral.add(scrollTarjetas); // Izquierda con tarjetas y categorías
    panelCentral.add(panelDerecho);   // Derecha con tabla

    panelTomarPedido.add(panelCentral, BorderLayout.CENTER);

        }
    public VistaMesero(String nombreMesero) {
       this.nombreMesero.setText(nombreMesero);
    }
    public void setModeloPedidosListos(ControlPedidos controlPedidos) {
            this.modeloPedidosListos = controlPedidos;
        }

       // Método público para que el controlador agregue platos
       public void agregarPlatoATabla(String nombre, int precio) {
        DefaultTableModel modelo = (DefaultTableModel) tablaPedido.getModel();
        modelo.addRow(new Object[]{nombre, precio});
    }
    private void inicializarMenuContextual() {
        Font fuenteGrande = new Font("Arial", Font.PLAIN, 16);
        menuContextual = new JPopupMenu();

        itemEnServicio = new JMenuItem("Cambiar a 'en servicio'");
        itemEnviarCaja = new JMenuItem("Enviar a caja");
        itemEnServicio.setFont(fuenteGrande);
        itemEnviarCaja.setFont(fuenteGrande);

        // También puedes agregar padding si quieres que se vean más grandes
        itemEnServicio.setMargin(new Insets(10, 20, 10, 20)); // top, left, bottom, right
        itemEnviarCaja.setMargin(new Insets(10, 20, 10, 20));

        menuContextual.add(itemEnServicio);
        menuContextual.add(itemEnviarCaja);
    }

    public void limpiarPanelDatosDerecha() {
        
        txtCedulaCliente2.setText("");
        txtIdPedido.setText("");
        modeloPedidoTabla.setRowCount(0);
        lblTotal.setText("");

    }

       
    public JButton getBtnTomarPedido() {
        return btnTomarPedido;
    }

    public JButton getBtnVerPedidos() {
        return btnVerPedidos;
    }

    public JButton getBtnCerrarSesion() {
        return btnCerrarSesion;
    }
    public JButton getBtnVerMesas(){ return btnVerMesas; }
    public CardLayout getCardLayoutMeseros(){return cardLayoutMeseros;}
    public JPanel getPanelContenido(){ return panelContenido;}
    public JButton getBtnRegistrarMesa(){ return btnRegistrarMesa; }
    public JButton getBtnGuardar(){ return btnGuardar;}
    public JTextField getTxtNumeroMesa(){ return txtNumeroMesa; }
    public JTable getTablaMesas(){ return tablaMesas;}
     // Getter para saber si "Disponible" está seleccionado
    public boolean isDisponibleSelected() {return rbDisponible.isSelected();}

    // Getter para saber si "Ocupada" está seleccionada
    public boolean isOcupadaSelected() {return rbOcupada.isSelected();}

    // También puedes tener un getter general que devuelva el texto seleccionado
    public String getEstadoSeleccionado() {
        if (rbDisponible.isSelected()) {
            return "Disponible";
        } else if (rbOcupada.isSelected()) {
            return "Ocupada";
        }
        return null; // Ninguno seleccionado
    }
    //----------getter tomar pedido---------------
    public DefaultTableModel getModeloPlatos() {return modeloPlatos;}
 
    public JTable getTablaPedido() {return tablaPedido;}
    public JComboBox<MesaPrototipo> getComboMesas() {return comboMesas;}
    public JButton getBtnEscogerPlatos(){ return btnEscogerPlatos;}
    //public JButton getBtnEmpezarPedido(){ return btnEmpezarPedido;}
    public JTextField getTxtIdPedido(){ return txtIdPedido;}
    
    public DefaultTableModel getModeloPedidoTabla() {
        return modeloPedidoTabla;
    }
    public  JButton getBtnNuevoPedido(){return btnNuevoPedido; }
    public  JButton getBtnBuscar(){return btnBuscar; }
    public  JButton getBtnCerrarPedido(){return btnCerrarPedido; }
    public JLabel getLblTotal(){return lblTotal;}
    public JButton getBtnEnviarCocina(){return btnEnviarCocina; }
    public int getFilaSeleccionadaPedido() {return tablaPedido.getSelectedRow(); }
    
    public DefaultTableModel getModeloPedidosListos() {return tabalaModeloPedidosListos;}
    //public JTable getTablaPedidos() {return tablaPedidos;}
    public JTable getTablaPedidosListos() {return tablaPedidosListos;}
    public JButton getBtnActualizarPedidosListos() {return btnActualizarPedidosListos;}
    
    public JPopupMenu getmenuContextual(){return menuContextual;}
    public JMenuItem getItemEnServicio() {
    return itemEnServicio;
}

    public JMenuItem getItemEnviarCaja() {return itemEnviarCaja; }
    public String getTxtCedulaCliente2(){return txtCedulaCliente2.getText(); }

    

}

