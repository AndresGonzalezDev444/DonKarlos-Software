
package Controlador;

import Modelo.ModeloLogin;
import Vista.VistaLogin;
import Vista.VistaRegistrarAdministrador;
import Modelo.ModeloRegistrarAdministrador;
import Controlador.ControlPedidos;
import Controlador.ControladorRegistrarAdministrador;
import Modelo.PedidoTemporalPrototipo;
import Modelo.ModeloCocinero;
import Vista.VistaCocineros;
import Vista.VistaMesero;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

public class ControladorLogin {
    
    private VistaLogin vistaLogin;
    private ModeloLogin modeloLogin;
    private VistaRegistrarAdministrador vistaAdministrador;
    private ModeloRegistrarAdministrador modeloAdministrador;
    private ControladorRegistrarAdministrador controladorRegistrarAdministrador;
    private ModeloCocinero modeloCocinero;
    private VistaCocineros vistaCocinero;
    private ControlPedidos controladorPedidos;

    public ControladorLogin(VistaLogin vistaLogin, ModeloLogin modeloLogin) {
        this.vistaLogin = vistaLogin;
        this.modeloLogin = modeloLogin;
        this.modeloCocinero = new ModeloCocinero(); 
        //this.vistaCocinero = new VistaCocineros();
        Controlador.ControlPedidos controlPedidos = new Controlador.ControlPedidos();
        
        
        // Mostrar/ocultar botón según si existe un administrador
        boolean existeAdmin = modeloLogin.existeAdministrador();
        vistaLogin.mostrarBotonRegistrarAdministrador(!existeAdmin);
      // Acción para el botón Registrar Administrador
        vistaLogin.getBtnRegistrarAdministrador().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                if (!modeloLogin.existeAdministrador()) {
                    vistaAdministrador = new VistaRegistrarAdministrador();
                    modeloAdministrador = new ModeloRegistrarAdministrador();
                    controladorRegistrarAdministrador = new ControladorRegistrarAdministrador(vistaAdministrador, modeloAdministrador, vistaLogin);
                    vistaAdministrador.setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(vistaLogin, "Ya existe un administrador registrado.", "Registro no permitido", JOptionPane.WARNING_MESSAGE);
                }
            }
        });
  
     
    //------------------------------------------------------------------------------
        this.vistaLogin.getBtnLogin().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = vistaLogin.getNombre();
                char[] contraseñaChars = vistaLogin.getContraseña();
                String contraseña = new String(contraseñaChars);


                String tipoUsuario = modeloLogin.obtenerTipoUsuario(nombre, contraseña);

                if (tipoUsuario == null) {
                    JOptionPane.showMessageDialog(vistaLogin, "Nombre o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
                } else if (tipoUsuario.equals("inactivo")) {
                    JOptionPane.showMessageDialog(vistaLogin, "Usuario inactivo. Para activarlo, comuníquese con el administrador.", "Usuario Inactivo", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(vistaLogin, "¡Login exitoso como " + tipoUsuario + "!");

                    vistaLogin.dispose(); // Cierra la ventana de login

                    switch (tipoUsuario) {
                        case "administrador":
                            System.out.print("Hola Administrador");
                            Vista.VistaAdministrador admin = new Vista.VistaAdministrador();
                            new ControladorAdministrador(admin);
                            admin.setVisible(true);
                            break;

                        case "mesero":
                            // Obtén el ID del mesero con el ModeloLogin
                            Modelo.ModeloLogin modeloLogin = new Modelo.ModeloLogin();
                            int idMesero = modeloLogin.obtenerIdUsuario(nombre, contraseña);
                            System.out.print("Hola mesero");
                            if (idMesero != -1) {
                                Vista.VistaMesero vistaMesero = new Vista.VistaMesero();
                                
                                //Restaurante restaurante = new Restaurante(); // Puedes pasar uno global si ya lo tienes
                                new ControladorMesero(vistaMesero, idMesero, controlPedidos);
                                vistaMesero.setVisible(true);
                            } else {
                                JOptionPane.showMessageDialog(null, "Error al obtener ID del mesero.");
                            }
                            break;


                        case "cajero":
                            System.out.print("Hola cajero");

                            Vista.VistaCajero vistaCajero = new Vista.VistaCajero();
                            Modelo.ModeloCajero modeloCajero = new Modelo.ModeloCajero();
                            Controlador.ControladorCajero controladorCajero = new Controlador.ControladorCajero(vistaCajero, modeloCajero);

                            vistaCajero.setVisible(true);

                            break;

                        case "cocinero":
                            System.out.println("Hola cocinero");

                            // Crear la instancia compartida del modelo de pedidos
                            ControlPedidos controlPedidos = new ControlPedidos();

                            // Crear vistas y modelo
                            Vista.VistaCocineros cocinero = new Vista.VistaCocineros();
                            Vista.VistaMesero mesero = new Vista.VistaMesero();
                            ModeloCocinero modelo = new ModeloCocinero();

                            // Establecer el modelo compartido en ambas vistas
                            mesero.setModeloPedidosListos(controlPedidos); // ← este método debe existir
                            cocinero.setModeloPedidos(controlPedidos);     // ← este método también

                            // Crear el controlador del cocinero, pasando ambas vistas y el modelo
                            ControladorCocinero controladorCocinero = new ControladorCocinero(cocinero, mesero, modelo, controlPedidos);

                            // Enlazar las vistas si es necesario
                            controladorCocinero.setVistaMesero(mesero);

                            // Mostrar las vistas
                            cocinero.setVisible(true);
                            //mesero.setVisible(true); // puedes poner false si solo el cocinero lo ve

                            break;




                        case "cliente":
                            System.out.print("Hola cliente");
                            //Vista.VistaCliente cliente = new Vista.VistaCliente();
                            //new ControladorCliente(cliente);
                            //cliente.setVisible(true);
                            break;

                        default:
                            JOptionPane.showMessageDialog(null, "Tipo de usuario desconocido.");
                    }
                }
            }
        });
    }}
