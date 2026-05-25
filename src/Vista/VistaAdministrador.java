
package Vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;


public class VistaAdministrador extends JFrame {

    private JPanel panelTop, panelSuperior, panelBotones, panelContenido;
    private JPanel panelSuperiorDerecho, panelSuperiorIzquierdo, panelDatosPlato;
    private JPanel panelUsuarios, panelPlatos, panelInventario, panelReportes, panelEditarAdministrador, panelRegistrarUsuarios, panelDatosUsuario;
    private JLabel bienvenido, nombreAdm, buscarUsuario, jlRegisUsuario, buscarPlato;
    private JTextField entradaBusqueda, entradaBusquedaPalto;
    private JButton cerrar, imgBuscar, regisUsuario;
    private JButton btnUsuarios, btnPlatos, btnInventario, btnReportes, btnEditarAdm, btnRegistrar, btnRegistrarPlato;
    private JTextField txtDatoRol, txtDatoCedula, txtDatoNombre, txtDatoApellido, txtDatoTelefono, txtDatoContrasena, txtDatoNombrePlato, txtDatoIdPlato;
    private JTextField txtDatoPrecioPlato, txtDatoDescripcionPlato;
    private JButton btnActualizar, btnEliminar, imgBuscarPlato, btnSeleccionarFoto;
    private JTextField txtNombrePlato, txtPrecioPlato, txtIdPlato, txtDescripcionPlato, txtDatoCategoria;
    private JTextField txtDatoIdPlatoEd, txtDatoNombrePlatoEd, txtDatoPrecioPlatoEd, txtDatoDescripcionPlatoEd, entradaBusquedaPlato;
   
    String[] categorias = {"Todos", "Mesero", "Cajero", "Cliente", "Cocinero", "Inactivos"};
    String[] columnasMostrarUsuarios = {"CEDULA", "NOMBRE", "APELLIDO", "TELEFONO", "ROL", "ESTADO"};
    
    String[] categoriasPlatos = {"Todos", "Chuletas", "Asados", "Porciones", "Bebidas", "Inactivos"};
    String[] columnasMostrarPlatos = {"ID", "NOMBRE", "PRECIO", "DESCRIPCION", "CATEGORIA", "DISPONIBLE", "ESTADO"};
    private JButton regisPlato;
    public JTextField txtNombre;
    public JTextField txtApellido;
    public JTextField txtId;
    public JTextField txtTelefono;
    public JPasswordField txtContrasena;

    public JRadioButton rbCajero;
    public JRadioButton rbMesero;
    public JRadioButton rbCocinero;
    public JRadioButton rbCliente;
    public ButtonGroup grupoRol;
    
    public JComboBox comboCategorias;
    public JComboBox jcCategoriasPlatos; //combobox para filtrar (arreglo categoriasPlatos []
    
    private DefaultTableModel modeloTabla;
    private JTable tablaUsuarios;
    
    private DefaultTableModel modeloTablaPlatos;
    private JTable tablaPlatos;
    
    private JCheckBox estadoActivoInactivo;
    
    private JComboBox comboDisponiblePlato;
    private JComboBox comboEstadoPlato;
    private JComboBox comboDisponiblePlatoEd;
    private JComboBox comboEstadoPlatoEd;

    private JRadioButton rbChuletas;
    private JRadioButton rbAsados;
    private JRadioButton rbPorciones;
    private JRadioButton rbBebidas;
    private ButtonGroup grupoCategoria;
    
    private JRadioButton rbChuletasEd;
    private JRadioButton rbAsadosEd;
    private JRadioButton rbPorcionesEd;
    private JRadioButton rbBebidasEd;
    private ButtonGroup grupoCategoriaEd;
    private JButton btnActualizarPlato;
    private JButton btnEliminarPlato;
    private JPanel panelRegistrarPlatos;


    private JLabel lblFotoPlato;
    private String rutaFotoPlato;
    private JLabel lblFotoPlatoEd;
    private JButton btnSeleccionarFotoEd;
    private String rutaFotoPlatoEd;
    private JButton btnCargar;
   
    
    private JPanel panelRegistrarPlato;
    
    //private PanelPlatosAdministrador PanelPlatosAdministrador;
    
    private CardLayout cardLayout;
    
    private JTable tablaInventario;
    private DefaultTableModel modeloInventario;
 
    public VistaAdministrador() {
        setTitle("Panel de Administrador");
        setSize(800, 520);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);  // Desactiva el cambio de tamaño
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());  
        
     
        
        crearGUI();
        craerPanelContenido();  // Panel central

        // Agrega panelTop al norte
        add(panelTop, BorderLayout.NORTH);

        // Agrega panelContenido al centro
        add(panelContenido, BorderLayout.CENTER);
        
        setVisible(true);
    }
        
    private void crearGUI(){
        // Panel contenedor superior (panelTop)
        panelTop = new JPanel();
        panelTop.setLayout(new BorderLayout());
        
        crearPanelSuperior();   // crea panelSuperior
        crearPanelBotones();    // crea panelBotones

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
        
        bienvenido = new JLabel("Bienvenido");
        bienvenido.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 18));
        bienvenido.setBorder(new EmptyBorder(5, 10, 0, 10));
        bienvenido.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperiorIzquierdo.add(bienvenido, BorderLayout.WEST);
        
        nombreAdm = new JLabel("Administrador");nombreAdm.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 18));
        nombreAdm.setBorder(new EmptyBorder(5, 10, 0, 10));
        nombreAdm.setHorizontalAlignment(SwingConstants.LEFT);
        panelSuperiorIzquierdo.add(nombreAdm, BorderLayout.EAST);
        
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

        btnUsuarios = new JButton("USUARIOS");
        btnUsuarios.setFocusPainted(false);
        btnUsuarios.setBackground(new Color(200, 200, 255));
        btnUsuarios.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnUsuarios.setMargin(new Insets(10, 0, 10, 0));  // top, left, bottom, right
        btnPlatos = new JButton("PLATOS");
        btnPlatos.setFocusPainted(false);
        btnPlatos.setBackground(new Color(200, 200, 255));
        btnPlatos.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPlatos.setMargin(new Insets(10, 0, 10, 0));
        btnInventario = new JButton("INVENTARIO");
        btnInventario.setFocusPainted(false);
        btnInventario.setBackground(new Color(200, 200, 255));
        btnInventario.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnInventario.setMargin(new Insets(10, 0, 10, 0));
        btnReportes = new JButton("REPORTES");
        btnReportes.setFocusPainted(false);
        btnReportes.setBackground(new Color(200, 200, 255));
        btnReportes.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnReportes.setMargin(new Insets(10, 0, 10, 0));
        btnEditarAdm = new JButton("EDITAR ADM");
        btnEditarAdm.setFocusPainted(false);
        btnEditarAdm.setBackground(new Color(200, 200, 255));
        btnEditarAdm.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnEditarAdm.setMargin(new Insets(10, 0, 10, 0));

        panelBotones.add(btnUsuarios);
        panelBotones.add(btnPlatos);
        panelBotones.add(btnInventario);
        panelBotones.add(btnReportes);
        panelBotones.add(btnEditarAdm);
    }
    private void craerPanelContenido(){
        cardLayout = new CardLayout(); // Asignamos al atributo
        panelContenido = new JPanel(cardLayout);
        panelContenido.setBackground(Color.WHITE);
        panelContenido.setPreferredSize(new Dimension(0, 380));
        
         // Crear instancia del panel de platos
        //Vista.PanelPlatosAdministrador panelPlatos = new PanelPlatosAdministrador();
    
        // Agregar paneles
        //panelContenido.add(panelPlatos.crearPanelRegistrarPlatos(), "registrarPlatos");
        
        // Llama aquí a los métodos que crean los paneles
        panelUsuarios();
        panelPlatos();
        panelInventario();
        panelReportes();
        panelEditarAdministrador();
        crearPanelRegistrarUsuarios();
        crearPanelDatosUsuario();
        crearPanelRegistrarPlatos();
        crearPanelDatosPlatos();
        
        
        cardLayout.show(panelContenido, "usuarios"); //para mostrar un panel por defecto
    }
    private void panelUsuarios(){
        // Panel de contenido (centro)
        panelUsuarios = new JPanel();
        panelUsuarios.setLayout(new BorderLayout());
        panelUsuarios.setBackground(Color.GREEN);
        //panelUsuarios.add(new JLabel("Aquí va el CRUD de usuarios"));
        panelUsuarios.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelUsuarios, "usuarios");

        JPanel panelUsuariosSuperior = new JPanel();
        panelUsuariosSuperior.setLayout(new BorderLayout());
        panelUsuarios.add(panelUsuariosSuperior, BorderLayout.NORTH);
                
        JPanel panelUsuariosCentral = new JPanel();
        panelUsuariosCentral.setLayout(new BorderLayout());
        panelUsuarios.setBackground(Color.PINK);
        panelUsuarios.add(panelUsuariosCentral, BorderLayout.CENTER);
        //-----------------panel USUARIOS SUPERIOR-----------------------   
        JPanel panelUsuariosSuperiorUno = new JPanel();
        panelUsuariosSuperiorUno.setLayout(new FlowLayout(FlowLayout.CENTER)); // Alineados a la izquierda
        panelUsuariosSuperior.add(panelUsuariosSuperiorUno, BorderLayout.NORTH);
        
        //------------BUSCAR USUARIO--------------
        buscarUsuario = new JLabel("BUSCAR USUARIO");
        buscarUsuario.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        buscarUsuario.setBorder(new EmptyBorder(0, 10, 0, 10));
        panelUsuariosSuperiorUno.add(buscarUsuario, BorderLayout.NORTH);
        
        entradaBusqueda = new JTextField();
        entradaBusqueda.setPreferredSize(new Dimension(400, 30)); // 200 px de ancho, 30 px de alto
        entradaBusqueda.setBorder(BorderFactory.createEmptyBorder());
        entradaBusqueda.setFont(new Font("Arial", Font.PLAIN, 14)); //Fuente
        //entradaBusqueda.setForeground(new Color(253, 255, 254 )); // Color del texto
        entradaBusqueda.setBackground(Color.LIGHT_GRAY); // 🟨 Fondo
        panelUsuariosSuperiorUno.add(entradaBusqueda, BorderLayout.NORTH);
        
        ImageIcon iconoSearch = new ImageIcon(getClass().getResource("/Img/Search.png"));
        Image imagenEscalada = iconoSearch.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        ImageIcon imgBusqueda = new ImageIcon(imagenEscalada);
        imgBuscar = new JButton(imgBusqueda);
        panelUsuariosSuperiorUno.add(imgBuscar, BorderLayout.NORTH);
        //---------------fin panel USUARIOS SUPERIOR-----------------------
       // Panel contenedor principal (horizontal)
        JPanel panelUsuariosSuperiorDos = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelUsuariosSuperior.add(panelUsuariosSuperiorDos, BorderLayout.CENTER);

        //------ FILTRAR USURIOS (alineado a la izquierda)-----------
        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jlRegisUsuario = new JLabel("FILTRAR USUARIOS POR:");
        jlRegisUsuario.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        jlRegisUsuario.setBorder(new EmptyBorder(5, 10, 0, 10));

        comboCategorias = new JComboBox<>(categorias);
        comboCategorias.setFont(new Font("Sitka Banner", Font.PLAIN, 14));

        panelFiltro.add(jlRegisUsuario);
        panelFiltro.add(comboCategorias);

        //------------Panel para el botón REGISTRAR USUARIO (centro-derecha)-------
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        regisUsuario = new JButton("REGISTRAR USUARIO");
        regisUsuario.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        regisUsuario.setPreferredSize(new Dimension(300, 30)); // ancho x alto
        regisUsuario.setBorder(new EmptyBorder(5, 10, 0, 10));
        panelBoton.add(regisUsuario);

        // Agregar ambos subpaneles al contenedor
        panelUsuariosSuperiorDos.add(panelFiltro);
        panelUsuariosSuperiorDos.add(panelBoton);
        
        //------------------INICIO PANEL PARA REGISTRAR (INGRESAR DATOS Y GUARDAR) USUARIOS-----------
        panelRegistrarUsuarios = new JPanel();
        panelRegistrarUsuarios.setLayout(new BorderLayout());
        panelRegistrarUsuarios.setBackground(Color.GREEN);
        //panelUsuarios.add(new JLabel("Aquí va el CRUD de usuarios"));
        panelRegistrarUsuarios.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelRegistrarUsuarios);
        //--------------------------------------------------------------------------------------------

        
        //------------------------INICIO VISTA PANELUSUARIOCENTRAL---------------------------------
        modeloTabla = new DefaultTableModel(columnasMostrarUsuarios, 0); // 0 filas inicialmente
        tablaUsuarios = new JTable(modeloTabla);
        
        JScrollPane scrollTabla = new JScrollPane(tablaUsuarios);
        panelUsuariosCentral.add(scrollTabla, BorderLayout.CENTER);    
        
        //---------------------------------------------------------    
    }
    public JPanel crearPanelRegistrarUsuarios() {
        panelRegistrarUsuarios = new JPanel(new BorderLayout());
        panelRegistrarUsuarios.setBackground(Color.GREEN);
        panelContenido.add(panelRegistrarUsuarios, "Registrar");

        JLabel titulo = new JLabel("Registrar Usuario", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelRegistrarUsuarios.add(titulo, BorderLayout.NORTH);

        // Crear una fuente personalizada
        Font fuenteEtiqueta = new Font("Arial", Font.BOLD, 16); // (nombre, estilo, tamaño)
        Font fuenteCampo = new Font("Arial", Font.PLAIN, 14);   // para los campos de texto

        JPanel formulario = new JPanel(new GridLayout(6, 2, 10, 10));
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 60));

        // Campos
        JLabel nombreLabel = new JLabel("Nombre:");
        nombreLabel.setFont(fuenteEtiqueta);
        txtNombre = new JTextField();
        txtNombre.setFont(fuenteCampo);

        JLabel apellidoLabel = new JLabel("Apellido:");
        apellidoLabel.setFont(fuenteEtiqueta);
        txtApellido = new JTextField();
        txtApellido.setFont(fuenteCampo);

        JLabel idLabel = new JLabel("Id:");
        idLabel.setFont(fuenteEtiqueta);
        txtId = new JTextField();
        txtId.setFont(fuenteCampo);

        JLabel telefonoLabel = new JLabel("Teléfono:");
        telefonoLabel.setFont(fuenteEtiqueta);
        txtTelefono = new JTextField();
        txtTelefono.setFont(fuenteCampo);

        JLabel contrasenaLabel = new JLabel("Contraseña:");
        contrasenaLabel.setFont(fuenteEtiqueta);
        txtContrasena = new JPasswordField();
        txtContrasena.setFont(fuenteCampo);

        // Agregar componentes al formulario
        formulario.add(nombreLabel);
        formulario.add(txtNombre);
        formulario.add(apellidoLabel);
        formulario.add(txtApellido);
        formulario.add(idLabel);
        formulario.add(txtId);
        formulario.add(telefonoLabel);
        formulario.add(txtTelefono);
        formulario.add(contrasenaLabel);
        formulario.add(txtContrasena);


        // Roles
        grupoRol = new ButtonGroup();
        rbCajero = new JRadioButton("Cajero");
        rbMesero = new JRadioButton("Mesero");
        rbCocinero = new JRadioButton("Cocinero");
        rbCliente = new JRadioButton("Cliente");
        grupoRol.add(rbCajero);
        grupoRol.add(rbMesero);
        grupoRol.add(rbCocinero);
        grupoRol.add(rbCliente);

        JPanel panelRoles = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelRoles.add(rbCajero);
        panelRoles.add(rbMesero);
        panelRoles.add(rbCocinero);
        panelRoles.add(rbCliente);

        formulario.add(new JLabel("Rol:"));
        formulario.add(panelRoles);

        panelRegistrarUsuarios.add(formulario, BorderLayout.CENTER);

        btnRegistrar = new JButton("REGISTRAR");
        panelRegistrarUsuarios.add(btnRegistrar, BorderLayout.SOUTH);
        btnRegistrar.setPreferredSize(new Dimension(200, 50));
        btnRegistrar.setFont(new Font("Arial", Font.BOLD, 18));
        btnRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        //btnRegistrar.setBackground(new Color(101, 106, 217 )); // (azul)
        btnRegistrar.setFocusPainted(false);

        return panelRegistrarUsuarios;
    }
    public JPanel crearPanelDatosUsuario() {
        panelDatosUsuario = new JPanel(new BorderLayout());
        panelDatosUsuario.setBackground(Color.GREEN);
        panelContenido.add(panelDatosUsuario, "DatosUsuario");

        // ---------- Panel del Título (NORTE) ----------
        JLabel titulo = new JLabel("DATOS DEL USUARIO", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        JPanel panelTitulo = new JPanel();
        panelTitulo.setBackground(new Color(237, 243, 226));
        panelTitulo.add(titulo);
        panelDatosUsuario.add(panelTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 60));
        panelFormulario.setBackground(Color.LIGHT_GRAY);

        Font fuenteCampos = new Font("SansSerif", Font.PLAIN, 16); // Fuente general

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10); // Márgenes más cómodos
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;
        gbc.gridy = 0;

        JLabel lblRol = new JLabel("Cargo:");
        lblRol.setFont(fuenteCampos);
        panelFormulario.add(lblRol, gbc);
        gbc.gridx = 1;
        txtDatoRol = new JTextField(25);
        txtDatoRol.setFont(fuenteCampos);
        txtDatoRol.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoRol, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setFont(fuenteCampos);
        panelFormulario.add(lblCedula, gbc);
        gbc.gridx = 1;
        txtDatoCedula = new JTextField(25);
        txtDatoCedula.setFont(fuenteCampos);
        txtDatoCedula.setEditable(false);
        txtDatoCedula.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoCedula, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(fuenteCampos);
        panelFormulario.add(lblNombre, gbc);
        gbc.gridx = 1;
        txtDatoNombre = new JTextField(25);
        txtDatoNombre.setFont(fuenteCampos);
        txtDatoNombre.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoNombre, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setFont(fuenteCampos);
        panelFormulario.add(lblApellido, gbc);
        gbc.gridx = 1;
        txtDatoApellido = new JTextField(25);
        txtDatoApellido.setFont(fuenteCampos);
        txtDatoApellido.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoApellido, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(fuenteCampos);
        panelFormulario.add(lblTelefono, gbc);
        gbc.gridx = 1;
        txtDatoTelefono = new JTextField(25);
        txtDatoTelefono.setFont(fuenteCampos);
        txtDatoTelefono.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoTelefono, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setFont(fuenteCampos);
        panelFormulario.add(lblContrasena, gbc);
        gbc.gridx = 1;
        txtDatoContrasena = new JTextField(25);
        txtDatoContrasena.setFont(fuenteCampos);
        txtDatoContrasena.setBorder(BorderFactory.createEmptyBorder());
        panelFormulario.add(txtDatoContrasena, gbc);

        gbc.gridx = 0; gbc.gridy++;
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(fuenteCampos);
        panelFormulario.add(lblEstado, gbc);
     
        gbc.gridx = 1;
        estadoActivoInactivo = new JCheckBox("Activo");
        estadoActivoInactivo.setFont(fuenteCampos);
        estadoActivoInactivo.setBackground(Color.LIGHT_GRAY); // para que combine con el fondo
        estadoActivoInactivo.setFocusable(false);
        estadoActivoInactivo.setSelected(true); // Valor por defecto
        
        panelFormulario.add(estadoActivoInactivo, gbc);


        panelDatosUsuario.add(panelFormulario, BorderLayout.CENTER);


        // ---------- Panel de Botones (SUR) ----------
        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotones.setBackground(Color.GREEN);
        btnActualizar = new JButton("Actualizar");
        btnEliminar = new JButton("Desactivar Usuario");

        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);

        panelDatosUsuario.add(panelBotones, BorderLayout.SOUTH);
        return panelDatosUsuario;
    }
    public void limpiarCamposUsuario() {
        txtDatoCedula.setText("");
        txtDatoNombre.setText("");
        txtDatoApellido.setText("");
        txtDatoTelefono.setText("");
        txtDatoRol.setText("");
        txtDatoContrasena.setText("");
        estadoActivoInactivo.setSelected(false);
    }

//-------------------------PANEL Y METODOS PLATOS-----------------------------------------------
    private void panelPlatos() {
        // Panel principal de Platos
        panelPlatos = new JPanel(new BorderLayout());
        panelPlatos.setBackground(Color.GREEN);
        panelPlatos.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelPlatos, "Platos");

        //---------------------- PANEL SUPERIOR -----------------------
        JPanel panelPlatosSuperior = new JPanel(new BorderLayout());
        panelPlatos.add(panelPlatosSuperior, BorderLayout.NORTH);

        JPanel panelPlatosSuperiorUno = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelPlatosSuperior.add(panelPlatosSuperiorUno, BorderLayout.NORTH);

        // Etiqueta "Buscar plato"
        buscarPlato = new JLabel("BUSCAR PLATO");
        buscarPlato.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        buscarPlato.setBorder(new EmptyBorder(5, 10, 0, 10));
        panelPlatosSuperiorUno.add(buscarPlato);

        // Campo de texto para búsqueda
        entradaBusquedaPlato = new JTextField();
        entradaBusquedaPlato.setPreferredSize(new Dimension(400, 30));
        entradaBusquedaPlato.setBorder(BorderFactory.createEmptyBorder());
        entradaBusquedaPlato.setFont(new Font("Arial", Font.PLAIN, 14));
        entradaBusquedaPlato.setBackground(Color.LIGHT_GRAY);
        panelPlatosSuperiorUno.add(entradaBusquedaPlato);

        // Botón buscar con ícono
        ImageIcon iconoSearch = new ImageIcon(getClass().getResource("/Img/Search.png"));
        Image imagenEscalada = iconoSearch.getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH);
        ImageIcon imgBusqueda = new ImageIcon(imagenEscalada);
        imgBuscarPlato = new JButton(imgBusqueda);
        panelPlatosSuperiorUno.add(imgBuscarPlato);

        //---------------------- FILTRO Y BOTÓN REGISTRAR -----------------------
        JPanel panelPlatosSuperiorDos = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panelPlatosSuperior.add(panelPlatosSuperiorDos, BorderLayout.CENTER);

        // Panel filtro por categoría
        JPanel panelFiltro = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel jlRegisPlatos = new JLabel("FILTRAR PLATOS POR:");
        jlRegisPlatos.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        jlRegisPlatos.setBorder(new EmptyBorder(5, 10, 0, 10));

        jcCategoriasPlatos = new JComboBox<>(categoriasPlatos);
        jcCategoriasPlatos.setFont(new Font("Sitka Banner", Font.PLAIN, 14));

        panelFiltro.add(jlRegisPlatos);
        panelFiltro.add(jcCategoriasPlatos);

        // Panel botón registrar plato
        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER));
        regisPlato = new JButton("REGISTRAR PLATO");
        regisPlato.setFont(new Font("Sitka Banner Semibold", Font.BOLD, 16));
        regisPlato.setPreferredSize(new Dimension(300, 30));
        regisPlato.setBorder(new EmptyBorder(5, 10, 0, 10));
        panelBoton.add(regisPlato);

        // Agregar filtros y botón al panel superior
        panelPlatosSuperiorDos.add(panelFiltro);
        panelPlatosSuperiorDos.add(panelBoton);

        //---------------------- PANEL CENTRAL (TABLA) -----------------------
        JPanel panelPlatosCentral = new JPanel(new BorderLayout());
        panelPlatosCentral.setBackground(Color.PINK);
        panelPlatos.add(panelPlatosCentral, BorderLayout.CENTER);

        modeloTablaPlatos = new DefaultTableModel(columnasMostrarPlatos, 0); // columnas predefinidas
        tablaPlatos = new JTable(modeloTablaPlatos);

        JScrollPane scrollTabla = new JScrollPane(tablaPlatos);
        panelPlatosCentral.add(scrollTabla, BorderLayout.CENTER);

        //---------------------- PANEL PARA REGISTRAR NUEVO PLATO -----------------------
        panelRegistrarPlato = new JPanel(new BorderLayout());
        panelRegistrarPlato.setBackground(Color.GREEN);
        panelRegistrarPlato.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelRegistrarPlato, "RegistrarPlatos");
    }

    private JPanel crearPanelRegistrarPlatos(){    
        panelRegistrarPlatos = new JPanel(new BorderLayout());
        panelRegistrarPlatos.setBackground(Color.GREEN);
        panelContenido.add(panelRegistrarPlatos, "RegisPlatos");

        JLabel titulo = new JLabel("Registrar Plato", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        panelRegistrarPlatos.add(titulo, BorderLayout.NORTH);

        Font fuenteEtiquetati = new Font("Arial", Font.BOLD, 16);
        Font fuenteCampo = new Font("Arial", Font.PLAIN, 14);

        // Panel principal con GridBagLayout
        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        formulario.setBackground(new Color(218, 222, 212));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // ===== COLUMNA IZQUIERDA =====
        int y = 0;
        gbc.gridx = 0;

        // Nombre
        gbc.gridy = y;
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(fuenteEtiquetati);
        formulario.add(lblNombre, gbc);
        gbc.gridx = 1;
        txtNombrePlato = new JTextField();
        txtNombrePlato.setFont(fuenteCampo);
        txtNombrePlato.setBorder(BorderFactory.createEmptyBorder());
        formulario.add(txtNombrePlato, gbc);
        y++;

        // Precio
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setFont(fuenteEtiquetati);
        formulario.add(lblPrecio, gbc);
        gbc.gridx = 1;
        txtPrecioPlato = new JTextField();
        txtPrecioPlato.setFont(fuenteCampo);
        txtPrecioPlato.setBorder(BorderFactory.createEmptyBorder());
        formulario.add(txtPrecioPlato, gbc);
        y++;

        // ID
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblId = new JLabel("ID:");
        lblId.setFont(fuenteEtiquetati);
        formulario.add(lblId, gbc);
        gbc.gridx = 1;
        txtIdPlato = new JTextField();
        txtIdPlato.setFont(fuenteCampo);
        txtIdPlato.setBorder(BorderFactory.createEmptyBorder());
        formulario.add(txtIdPlato, gbc);
        y++;

        // Descripción
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblDescripcion = new JLabel("Descripcion:");
        lblDescripcion.setFont(fuenteEtiquetati);
        formulario.add(lblDescripcion, gbc);
        gbc.gridx = 1;
        txtDescripcionPlato = new JTextField();
        txtDescripcionPlato.setFont(fuenteCampo);
        txtDescripcionPlato.setBorder(BorderFactory.createEmptyBorder());
        formulario.add(txtDescripcionPlato, gbc);
        y++;

        // Disponible
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblDisponible = new JLabel("Disponible:");
        lblDisponible.setFont(fuenteEtiquetati);
        formulario.add(lblDisponible, gbc);
        gbc.gridx = 1;
        comboDisponiblePlato = new JComboBox<>(new String[]{"Si", "No"});
        comboDisponiblePlato.setFont(fuenteCampo);
        formulario.add(comboDisponiblePlato, gbc);
        y++;

        // Estado
        gbc.gridx = 0; gbc.gridy = y;
        //formulario.add(new JLabel("Estado:"), gbc);
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(fuenteEtiquetati);
        formulario.add(lblEstado, gbc);
        gbc.gridx = 1;
        comboEstadoPlato = new JComboBox<>(new String[]{"Activo", "Inactivo"});
        comboEstadoPlato.setFont(fuenteCampo);
        formulario.add(comboEstadoPlato, gbc);
        y++;
        

        // Categoría
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblCategorias = new JLabel("Categoría:");
        formulario.add(lblCategorias, gbc);

        // Panel de botones
        gbc.gridx = 1;
        grupoCategoria = new ButtonGroup();
        rbChuletas = new JRadioButton("Chuletas");
        rbAsados = new JRadioButton("Asados");
        rbPorciones = new JRadioButton("Porciones");
        rbBebidas = new JRadioButton("Bebidas");

        // Agrupar botones
        
        grupoCategoria.add(rbChuletas);
        grupoCategoria.add(rbAsados);
        grupoCategoria.add(rbPorciones);
        grupoCategoria.add(rbBebidas);

        // Puedes seleccionar uno por defecto (opcional)
        rbChuletas.setSelected(true); // Para evitar null

        // Agregar a panel
        JPanel panelCategoria = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelCategoria.add(rbChuletas);
        panelCategoria.add(rbAsados);
        panelCategoria.add(rbPorciones);
        panelCategoria.add(rbBebidas);
        formulario.add(panelCategoria, gbc);
        y++;
        // ===== COLUMNA DERECHA =====
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = y + 1; // Que abarque toda la altura de los campos
        gbc.fill = GridBagConstraints.BOTH;

        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setBackground(new Color(197, 201, 190));
        lblFotoPlato = new JLabel("Sin imagen", JLabel.CENTER);
        lblFotoPlato.setPreferredSize(new Dimension(150, 150));
        lblFotoPlato.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        btnSeleccionarFoto = new JButton("Seleccionar Foto");
        btnSeleccionarFoto.setFont(fuenteCampo);
        panelFoto.add(lblFotoPlato, BorderLayout.CENTER);
        panelFoto.add(btnSeleccionarFoto, BorderLayout.SOUTH);

        formulario.add(panelFoto, gbc);

        panelRegistrarPlatos.add(formulario, BorderLayout.CENTER);

        // Botón registrar
        btnRegistrarPlato = new JButton("REGISTRAR");
        btnRegistrarPlato.setFont(new Font("Arial", Font.BOLD, 18));
        btnRegistrarPlato.setPreferredSize(new Dimension(200, 50));
        btnRegistrarPlato.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnRegistrarPlato.setFocusPainted(false);

        JPanel panelBoton = new JPanel();
        panelBoton.add(btnRegistrarPlato);

        panelRegistrarPlatos.add(panelBoton, BorderLayout.SOUTH);

        return panelRegistrarPlatos;
        }
    /*public void mostrarImagenPlato(String ruta) {
        rutaFotoPlato = ruta; // guarda la ruta si la necesitas luego
        ImageIcon icon = new ImageIcon(new ImageIcon(ruta).getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH));
        lblFotoPlato.setText("");
        lblFotoPlato.setIcon(icon);
    }*/
    public void mostrarImagenPlato(String ruta) {
        ImageIcon icono = new ImageIcon(ruta);
        Image imagenEscalada = icono.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        lblFotoPlato.setIcon(new ImageIcon(imagenEscalada));
        lblFotoPlato.setText(""); // Borra texto "Sin imagen"
    }

    public void limpiarFormularioRegistroPlato() {
        // Limpiar campos de texto
        txtNombrePlato.setText("");
        txtPrecioPlato.setText("");
        txtIdPlato.setText("");
        txtDescripcionPlato.setText("");

        // Restablecer combos
        comboDisponiblePlato.setSelectedIndex(0); // "Si"
        comboEstadoPlato.setSelectedIndex(0);     // "Activo"

        // Limpiar selección de categoría (radio buttons)
        grupoCategoria.clearSelection();
        rbChuletas.setSelected(true); // Volver a la selección por defecto si deseas evitar null

        // Restablecer imagen
        lblFotoPlato.setText("Sin imagen");
        lblFotoPlato.setIcon(null); // Elimina cualquier imagen previa
    }


    public JPanel crearPanelDatosPlatos() {
        panelDatosPlato = new JPanel(new BorderLayout());
        panelDatosPlato.setBackground(Color.GREEN);
        panelContenido.add(panelDatosPlato, "DatosPlato");

        // ---------- Panel del Título ----------
        JLabel tituloDatoPlato = new JLabel("DATOS DEL PLATO", JLabel.CENTER);
        tituloDatoPlato.setFont(new Font("Arial", Font.BOLD, 18));
        JPanel panelTituloDatoPlato = new JPanel();
        panelTituloDatoPlato.setBackground(new Color(237, 243, 226));
        panelTituloDatoPlato.add(tituloDatoPlato);
        panelDatosPlato.add(panelTituloDatoPlato, BorderLayout.NORTH);

        // ---------- Panel del Formulario ----------
        JPanel panelFormularioPlatos = new JPanel(new GridBagLayout());
        panelFormularioPlatos.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panelFormularioPlatos.setBackground(new Color(218, 222, 212));

        Font fuenteEtiquetati = new Font("Arial", Font.BOLD, 16);
        Font fuenteCampo = new Font("SansSerif", Font.PLAIN, 16);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        int y = 0;

        // ---------- Columna de la Imagen (derecha) ----------
        GridBagConstraints gbcImagen = new GridBagConstraints();
        gbcImagen.gridx = 2;
        gbcImagen.gridy = 0;
        gbcImagen.gridheight = 6;
        gbcImagen.insets = new Insets(10, 30, 10, 10);
        gbcImagen.anchor = GridBagConstraints.NORTH;
        gbcImagen.fill = GridBagConstraints.BOTH;

        JPanel panelFoto = new JPanel(new BorderLayout());
        panelFoto.setPreferredSize(new Dimension(200, 250));
        panelFoto.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0)); // top, left, bottom, right
        panelFoto.setBackground(new Color(197, 201, 190));

        lblFotoPlatoEd = new JLabel("Sin imagen", JLabel.CENTER);
        lblFotoPlatoEd.setPreferredSize(new Dimension(200, 250));
        lblFotoPlatoEd.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        lblFotoPlatoEd.setHorizontalAlignment(JLabel.CENTER);
        lblFotoPlatoEd.setVerticalAlignment(JLabel.CENTER);

        btnSeleccionarFotoEd = new JButton("Seleccionar Foto");
        btnSeleccionarFotoEd.setFont(fuenteCampo);

        panelFoto.add(lblFotoPlatoEd, BorderLayout.CENTER);
        panelFoto.add(btnSeleccionarFotoEd, BorderLayout.SOUTH);


        panelFormularioPlatos.add(panelFoto, gbcImagen);

        // ---------- Fila 1: ID ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblId = new JLabel("ID:");
        lblId.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblId, gbc);

        gbc.gridx = 1;
        txtDatoIdPlatoEd = new JTextField(20);
        txtDatoIdPlatoEd.setEditable(false);
        txtDatoIdPlatoEd.setFont(fuenteCampo);
        txtDatoIdPlatoEd.setBorder(BorderFactory.createEmptyBorder());
        panelFormularioPlatos.add(txtDatoIdPlatoEd, gbc);
        y++;

        // ---------- Fila 2: Nombre ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblNombre, gbc);

        gbc.gridx = 1;
        txtDatoNombrePlatoEd = new JTextField(20);
        txtDatoNombrePlatoEd.setFont(fuenteCampo);
        txtDatoNombrePlatoEd.setBorder(BorderFactory.createEmptyBorder());
        panelFormularioPlatos.add(txtDatoNombrePlatoEd, gbc);
        y++;

        // ---------- Fila 3: Precio ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblPrecio, gbc);

        gbc.gridx = 1;
        txtDatoPrecioPlatoEd = new JTextField(20);
        txtDatoPrecioPlatoEd.setFont(fuenteCampo);
        txtDatoPrecioPlatoEd.setBorder(BorderFactory.createEmptyBorder());
        panelFormularioPlatos.add(txtDatoPrecioPlatoEd, gbc);
        y++;

        // ---------- Fila 4: Descripción ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblDescripcion, gbc);

        gbc.gridx = 1;
        txtDatoDescripcionPlatoEd = new JTextField(20);
        txtDatoDescripcionPlatoEd.setFont(fuenteCampo);
        txtDatoDescripcionPlatoEd.setBorder(BorderFactory.createEmptyBorder());
        panelFormularioPlatos.add(txtDatoDescripcionPlatoEd, gbc);
        y++;

        // ---------- Fila 5: Categoría ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblCategoria, gbc);

        gbc.gridx = 1;
        JPanel panelCategoria = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        panelCategoria.setBackground(Color.LIGHT_GRAY);
        rbChuletasEd = new JRadioButton("Chuletas");
        rbAsadosEd = new JRadioButton("Asados");
        rbPorcionesEd = new JRadioButton("Porciones");
        rbBebidasEd = new JRadioButton("Bebidas");
        grupoCategoriaEd = new ButtonGroup();
        grupoCategoriaEd.add(rbChuletasEd);
        grupoCategoriaEd.add(rbAsadosEd);
        grupoCategoriaEd.add(rbPorcionesEd);
        grupoCategoriaEd.add(rbBebidasEd);
        panelCategoria.add(rbChuletasEd);
        panelCategoria.add(rbAsadosEd);
        panelCategoria.add(rbPorcionesEd);
        panelCategoria.add(rbBebidasEd);
        panelFormularioPlatos.add(panelCategoria, gbc);
        y++;

        // ---------- Fila 6: Disponible y Estado (en línea) ----------
        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblDisponible = new JLabel("Disponible:");
        lblDisponible.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblDisponible, gbc);

        gbc.gridx = 1;
        comboDisponiblePlatoEd = new JComboBox<>(new String[]{"Si", "No"});
        comboDisponiblePlatoEd.setFont(fuenteCampo);
        panelFormularioPlatos.add(comboDisponiblePlatoEd, gbc);
        y++;

        gbc.gridx = 0; gbc.gridy = y;
        JLabel lblEstado = new JLabel("Estado:");
        lblEstado.setFont(fuenteEtiquetati);
        panelFormularioPlatos.add(lblEstado, gbc);

        gbc.gridx = 1;
        comboEstadoPlatoEd = new JComboBox<>(new String[]{"Activo", "Inactivo"});
        comboEstadoPlatoEd.setFont(fuenteCampo);
        panelFormularioPlatos.add(comboEstadoPlatoEd, gbc);
        y++;

        // ---------- Agregar formulario al centro ----------
        panelDatosPlato.add(panelFormularioPlatos, BorderLayout.CENTER);

        // ---------- Panel de Botones ----------
        JPanel panelBotonPlato = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        panelBotonPlato.setBackground(Color.GREEN);
        btnActualizarPlato = new JButton("Actualizar");
        btnEliminarPlato = new JButton("Desactivar Plato");
        panelBotonPlato.add(btnActualizarPlato);
        panelBotonPlato.add(btnEliminarPlato);
        panelDatosPlato.add(panelBotonPlato, BorderLayout.SOUTH);

        return panelDatosPlato;
    }

    public void mostrarImagenPlatoEd(String ruta) {
        ImageIcon icono = new ImageIcon(ruta);
        Image imagenEscalada = icono.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
        lblFotoPlatoEd.setIcon(new ImageIcon(imagenEscalada));
        lblFotoPlatoEd.setText(""); // Borra texto "Sin imagen"
    }


    public void limpiarCamposPlatoEd() {
        // Limpiar campos de texto
        txtDatoIdPlatoEd.setText("");
        txtDatoNombrePlatoEd.setText("");
        txtDatoPrecioPlatoEd.setText("");
        txtDatoDescripcionPlatoEd.setText("");

        // Restablecer imagen
        lblFotoPlatoEd.setIcon(null);
        lblFotoPlatoEd.setText("Sin imagen");
    }

    
 //-------------------------------FIN PLATOS-----------------------------------------------   
private void panelInventario() {
    panelInventario = new JPanel(new BorderLayout());
    panelInventario.setBackground(Color.WHITE);

    // Encabezados de la tabla
    String[] columnas = {"ID", "Nombre", "Cantidad", "Precio"};
    modeloInventario = new DefaultTableModel(columnas, 0);
    tablaInventario = new JTable(modeloInventario);

    // Scroll para la tabla
    JScrollPane scrollTabla = new JScrollPane(tablaInventario);
    scrollTabla.setPreferredSize(new Dimension(700, 300));
    panelInventario.add(scrollTabla, BorderLayout.CENTER);

    // Botón para cargar productos
    btnCargar = new JButton("Cargar productos");
    btnCargar.setFont(new Font("Segoe UI", Font.BOLD, 14));
    btnCargar.setBackground(new Color(200, 255, 200));

   
    // Panel inferior con botón
    JPanel panelBoton = new JPanel();
    panelBoton.add(btnCargar);
    panelInventario.add(panelBoton, BorderLayout.SOUTH);

    panelInventario.setPreferredSize(new Dimension(0, 380));
    panelContenido.add(panelInventario, "inventario");
}

       private void panelReportes() {
            // Crear modelo y pasarlo al controlador
            /*ModeloGraficos modeloGraficos = new ModeloGraficos();
            ControladorGraficos controladorGraficos = new ControladorGraficos(modeloGraficos);

            // Crear el panel del gráfico
            ChartPanel chartPanel = controladorGraficos.crearGraficoUsuarios();*/

            // Agregar el gráfico al panel de reportes
            panelReportes = new JPanel(new BorderLayout());
            //panelReportes.add(chartPanel, BorderLayout.CENTER);
            panelReportes.setPreferredSize(new Dimension(0, 380));

            panelContenido.add(panelReportes, "reportes");
        }

         private void panelEditarAdministrador(){
        // Panel de contenido (centro)
        panelEditarAdministrador = new JPanel();
        panelEditarAdministrador.setBackground(Color.RED);
        panelEditarAdministrador.add(new JLabel("Aquí va el CRUD ADMINISTRADOR"));
        panelEditarAdministrador.setPreferredSize(new Dimension(0, 380));
        panelContenido.add(panelEditarAdministrador, "editarAdmin");
    }
         
    //----------getter  para los botones----------
    public JButton getBtnUsuarios() {
        return btnUsuarios;
    }
    public JButton getBtnPlatos() {
        return btnPlatos;
    }
    public JButton getBtnInventario() {
        return btnInventario;
    }
    public JButton getBtnReportes() {
        return btnReportes;
    }
    public JButton getBtnEditarAdministrador() {
        return btnEditarAdm;
    }
    public JPanel getPanelContenido() {
        return panelContenido;
    }

    public CardLayout getCardLayout() {
        return cardLayout;
    }
    public JButton getBtnCerrar() {
        return cerrar;
    }
    //public JPanel getCrearPanelRegistrarUsuarios() {
        //return crearPanelRegistrarUsuarios;
    //}
    public JButton getBtnRegisUsuario() {
        return regisUsuario;
    }
    //-------------GETTER DATOS PARA REGISTRAR USUARIOS--------
    public String getNombre() {
        return txtNombre.getText();
    }

    public String getApellido() {
        return txtApellido.getText();
    }

    public int getId() {
    String texto = txtId.getText().trim();
    // Validación: ¿es un número entero?
    if (!texto.matches("\\d+")) {
        System.err.println("ID inválido. Debe ser un número.");
        return -1;
    }

        // Convertir a entero
        return Integer.parseInt(texto);
    }

    public String getTelefono() {
        return txtTelefono.getText();
    }

    public String getContrasena() {
        return new String(txtContrasena.getPassword());
    }

    public String getRol() {
        if (rbCajero.isSelected()) {
            return "Cajero";
        } else if (rbMesero.isSelected()) {
            return "Mesero";
        } else if (rbCocinero.isSelected()) {
            return "Cocinero";
        } else if (rbCliente.isSelected()) {
            return "Cliente";
        } else {
            return ""; // Si no seleccionó nada
        }     
    }
    public JButton getBtnRegistrar() {
        return btnRegistrar;
    }
    
    public String getCategoriaSeleccionada() {
        return (String) comboCategorias.getSelectedItem();
    }
    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }
    public void limpiarTabla() {
    DefaultTableModel model = (DefaultTableModel) tablaUsuarios.getModel();
    model.setRowCount(0);
    }
    public void agregarFilaTabla(Object[] fila) {
        DefaultTableModel model = (DefaultTableModel) tablaUsuarios.getModel();
        model.addRow(fila);
    }
    public JComboBox getComboCategorias() {
        return comboCategorias;
    }
    //--------GETTER DE LAS ENTRADAS DE DATOS USUARIOS (CRUD manejado por el administrador)
    public JButton getBtnBuscar() { return imgBuscar; }
    public JTextField getTxtDatoBuscarCedula() { return entradaBusqueda; }
    public JTextField getTxtDatoRol() { return txtDatoRol; }
    
    public JTextField getTxtDatoCedula() { return txtDatoCedula; }
    
    public JTextField getTxtDatoNombre() { return txtDatoNombre; }
    public JTextField getTxtDatoApellido() { return txtDatoApellido; }
    public JTextField getTxtDatoTelefono() { return txtDatoTelefono; }
    public JTextField getTxtDatoContrasena() { return txtDatoContrasena; }
    
    //--------GETTER BOTONES DATOS USUARIO (ACTUALIZAR, BORRAR, ACTIVAR)----
    public JButton getBtnActualizar() { return btnActualizar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    
    public JCheckBox getChkEstadoActivoInactivo() {return estadoActivoInactivo; }

    //---------------------------GETTER PLATOS----------------------------- 
    public JButton getBtnRegisPlato() {
        return regisPlato;
    }
    public JTextField getTxtDatoBuscarPlato() { return entradaBusquedaPlato; }
    
    public JTextField getTxtNombrePlato() { return txtNombrePlato; }
    public JTextField getTxtPrecioPlato() { return txtPrecioPlato; }
    public JTextField getTxtIdPlato() { return txtIdPlato; }
    public JTextField getTxtDescripcionPlato() { return txtDescripcionPlato; }
    //public JComboBox getcomboDisponiblePlato() { return comboDisponiblePlato; }
    public JComboBox getcomboEstadoPlato() { return comboEstadoPlato; }
    public String getDisponiblePlato() { return (String) comboDisponiblePlato.getSelectedItem(); }
    public String getEstadoPlato() { return (String) comboEstadoPlato.getSelectedItem(); }

    public String getCategoriaPlato() {
        if (rbChuletas.isSelected()) return "Chuletas";
        if (rbAsados.isSelected()) return "Asados";
        if (rbPorciones.isSelected()) return "Porciones";
        if (rbBebidas.isSelected()) return "Bebidas";
        return "";
    }




    //public String getTextoFotoPlato() { return lblFotoPlato.getText(); }
    public JLabel getTextoFotoPlato() {return lblFotoPlato;}

    public  JButton getBtnRegistrarPlato(){ return btnRegistrarPlato; }
    public  JButton getBtnImagenPlato(){ return btnSeleccionarFoto; }
    public String getRutaFotoPlato() { return rutaFotoPlato; }
    public void setRutaFotoPlato(String ruta) { this.rutaFotoPlato = ruta;}
    public void setRutaFotoPlatoEd(String ruta) { this.rutaFotoPlatoEd = ruta;}
    public String getRutaFotoPlatoEd() { return rutaFotoPlatoEd; }
    
    //----------filtrar platos---------
    public void limpiarTablaPlatos() {
        DefaultTableModel modelPlaos = (DefaultTableModel) tablaPlatos.getModel();
        modelPlaos.setRowCount(0);
    }
    public String getCategoriaPlatoSeleccionada() {
        return (String) jcCategoriasPlatos.getSelectedItem();
    }
    public void agregarFilaTablaPlatos(Object[] fila) {
        DefaultTableModel modelPlatos = (DefaultTableModel) tablaPlatos.getModel();
        modelPlatos.addRow(fila);
    }
    public JComboBox getComboCategoriasPlatos() {
        return jcCategoriasPlatos;
    }
    public JButton getBtnDatoBuscarId() { return imgBuscarPlato; }
    
    public JTextField getTxtDatoIdPlatoEd(){ return txtDatoIdPlatoEd; }
    public JTextField getTxtDatoNombrePlatoEd(){ return txtDatoNombrePlatoEd; }
    public JTextField getTxtDatoPrecioPlatoEd(){ return txtDatoPrecioPlatoEd; }
    public JTextField getTxtDatoDescripcionPlatoEd(){ return txtDatoDescripcionPlatoEd; }
    public String obtenerCategoriaSeleccionada() {
        if (rbChuletasEd.isSelected()) return "Chuletas";
        if (rbAsadosEd.isSelected()) return "Asados";
        if (rbPorcionesEd.isSelected()) return "Porciones";
        if (rbBebidasEd.isSelected()) return "Bebidas";
        return ""; // Por si ninguno está seleccionado
    }
    public JRadioButton getRbChuletasEd() { return rbChuletasEd; }
    public JRadioButton getRbAsadosEd() { return rbAsadosEd; }
    public JRadioButton getRbPorcionesEd() { return rbPorcionesEd; }
    public JRadioButton getRbBebidasEd() { return rbBebidasEd; }

    public String getDisponiblePlatoSeleccionado() {
        return (String) comboDisponiblePlatoEd.getSelectedItem();
    }
    public String getEstadoPlatoSeleccionado() {
        return (String) comboEstadoPlatoEd.getSelectedItem();
    }
      
    public JComboBox<String> getComboDisponiblePlatoEd() { return comboDisponiblePlatoEd; }
    public JComboBox<String> getComboEstadoPlatoEd() { return comboEstadoPlatoEd; }
    
    //-----------estos getter debuelven el valor exacto estos para editar---------
    public JLabel getLblFotoPlatoEd() { return lblFotoPlatoEd; }

    // Obtener el ID del plato
    public String getIdPlatoEd() {return txtDatoIdPlatoEd.getText();}

    // Obtener el nombre del plato
    public String getNombrePlatoEd() {return txtDatoNombrePlatoEd.getText();}

    // Obtener el precio del plato
    public String getPrecioPlatoEd() {return txtDatoPrecioPlatoEd.getText();}

    // Obtener la descripción del plato
    public String getDescripcionPlatoEd() {return txtDatoDescripcionPlatoEd.getText();}

    // Obtener la categoría seleccionada (RadioButton)
    public String getCategoriaPlatoEd() {
        if (rbChuletasEd.isSelected()) {
            return "Chuletas";
        } else if (rbAsadosEd.isSelected()) {
            return "Asados";
        } else if (rbPorcionesEd.isSelected()) {
            return "Porciones";
        } else if (rbBebidasEd.isSelected()) {
            return "Bebidas";
        }
        return null;
    }

    // Obtener si está disponible (ComboBox)
    public String getDisponiblePlatoEd() {return (String) comboDisponiblePlatoEd.getSelectedItem();}

    // Obtener el estado del plato (ComboBox)
    public String getEstadoPlatoEd() {return (String) comboEstadoPlatoEd.getSelectedItem();}
    //public Icon getFotoPlatoEdIcon() {return lblFotoPlatoEd.getIcon();}
    //public String getRutaImagenSeleccionada() { return lblFotoPlatoEd.getName(); }// Recupera la ruta guardada al seleccionar la imagen
     
    public String getTextoFotoPlatoEd() { return lblFotoPlatoEd.getText(); }
    public JLabel getTextoFotoPlatoEdit() { return lblFotoPlatoEd; }
    
    public JButton getBtnActualizarPlato() { return btnActualizarPlato; }
    public JButton getBtnEliminarPlato() { return btnEliminarPlato; }
    public JButton getBtnSeleccionarFotoEd() { return btnSeleccionarFotoEd; }
    public JButton getBtnCargar() { return btnCargar; }
    public DefaultTableModel getModeloInventario() {return modeloInventario; }
    public JTable getTablaInventario() {return tablaInventario;}
    public JButton getCerrar() { return cerrar; }


} 
