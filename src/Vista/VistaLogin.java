package Vista;

//---------------VENTANA PARA INGRESAR PARA TODOS LOS USUARIOS---------
//--------------SI EXISTE UN ADMINISTRADOR PRIMERO PEDIRA QUE REGISTRE UNO-------
import java.awt.*;
import java.io.File;
import javax.swing.*;

public class VistaLogin extends JFrame {
    private JLabel jlTitulo;
    private JTextField usuarioField;
    private JPasswordField contrasenaField;
    private JButton btnLogin, btnRegistrarAdministrador;
    private JPanel jpImagen, jpFormulario;

    public VistaLogin() {
        super("Login");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        GUI();
    }

    private void GUI() {
        setLayout(new GridLayout(1, 2)); // Dos columnas iguales

        // Panel izquierdo (imagen y título)
        jpImagen = new JPanel();
        jpImagen.setBackground(new Color(105, 168, 224));
        jpImagen.setLayout(new BoxLayout(jpImagen, BoxLayout.Y_AXIS));

        // Título
        jlTitulo = new JLabel("<html><div style='text-align: center;'>ADMINISTRACIÓN<br>RESTAURANTE</div></html>", SwingConstants.CENTER);
        jlTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        jlTitulo.setForeground(Color.WHITE);
        jlTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        jlTitulo.setBorder(BorderFactory.createEmptyBorder(30, 0, 20, 0));
        jpImagen.add(jlTitulo);

        // Espacio entre título e imagen
        jpImagen.add(Box.createVerticalStrut(20));

         //Imagen
         String ruta = "Img/dklogooP.png"; // ruta relativa al proyecto
        File archivo = new File(ruta);

        if (archivo.exists()) {
            ImageIcon icon = new ImageIcon(archivo.getAbsolutePath());
            Image img = icon.getImage().getScaledInstance(250, 200, Image.SCALE_SMOOTH);
            JLabel imageLabel = new JLabel(new ImageIcon(img));
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            jpImagen.add(imageLabel);
        } else {
            System.out.println("❌ No se encontró la imagen en: " + archivo.getAbsolutePath());
            JLabel imageLabel = new JLabel("Sin imagen");
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            jpImagen.add(imageLabel);
        }
        add(jpImagen);

        // Panel de la derecha (formulario)
        jpFormulario = new JPanel(new BorderLayout());

        JPanel panelCentro = new JPanel();
        panelCentro.setLayout(new BoxLayout(panelCentro, BoxLayout.Y_AXIS));
        panelCentro.setBorder(BorderFactory.createEmptyBorder(10, 20, 35, 20));
        
        // Crear la imagen
        ImageIcon iconUser = new ImageIcon(getClass().getResource("/img/user.png")); // Asegúrate de que esta ruta sea correcta
        Image imgUser = iconUser.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH); // Escala si quieres
        JLabel imageLabelSuperior = new JLabel(new ImageIcon(imgUser));
        imageLabelSuperior.setHorizontalAlignment(SwingConstants.CENTER);

        // Panel contenedor para ajustar el espacio debajo de la imagen
        JPanel imagePanel = new JPanel(new BorderLayout());
        imagePanel.setBorder(BorderFactory.createEmptyBorder(60, 0, 10, 0)); // <-- Espacio inferior
        imagePanel.add(imageLabelSuperior, BorderLayout.CENTER);

        // Agregar la imagen en la parte superior
        jpFormulario.add(imagePanel, BorderLayout.NORTH);


        usuarioField = new JTextField();
        usuarioField.setPreferredSize(new Dimension(200, 25));
        usuarioField.setMaximumSize(new Dimension(200, 25));
        usuarioField.setAlignmentX(Component.CENTER_ALIGNMENT);

        contrasenaField = new JPasswordField();
        contrasenaField.setPreferredSize(new Dimension(200, 25));
        contrasenaField.setMaximumSize(new Dimension(200, 25));
        contrasenaField.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnLogin = new JButton("Iniciar Sesión");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        btnRegistrarAdministrador = new JButton("Registar Administrador");
        btnRegistrarAdministrador.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentro.add(Box.createVerticalGlue());
        panelCentro.add(createCenteredLabel("Nombre:"));
        panelCentro.add(Box.createVerticalStrut(10));
        panelCentro.add(usuarioField);
        panelCentro.add(Box.createVerticalStrut(25));
        panelCentro.add(createCenteredLabel("Contraseña:"));
        panelCentro.add(Box.createVerticalStrut(10));
        panelCentro.add(contrasenaField);
        panelCentro.add(Box.createVerticalStrut(25));
        panelCentro.add(btnLogin);
        panelCentro.add(Box.createVerticalStrut(30));
        panelCentro.add(btnRegistrarAdministrador);
        panelCentro.add(Box.createVerticalGlue());

        jpFormulario.add(panelCentro, BorderLayout.CENTER);
        add(jpFormulario);
    }
    //----para centrar los elementos del formulario-------
    private JLabel createCenteredLabel(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        return label;
    }
    //------mostrar u ocultar boton de registrar administrador---
    public void mostrarBotonRegistrarAdministrador(boolean mostrar) {
        btnRegistrarAdministrador.setVisible(mostrar);
    }
   
    //---------------------------GETTER--------------
    public JButton getBtnLogin(){ return btnLogin;}

    public String getNombre() {return usuarioField.getText();}
    public char[] getContraseña() {return contrasenaField.getPassword(); }
    public JButton getBtnRegistrarAdministrador(){ return btnRegistrarAdministrador; }
}



