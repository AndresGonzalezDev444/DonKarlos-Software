
package Vista;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
//import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;


public class VistaRegistrarAdministrador extends JFrame{
    
    public JTextField txtNombre, txtApellido, txtCedula, txtContraseña, txtTelefono;
    public JButton btnAgregar;
    public JTextArea txtResultados;
    
    public VistaRegistrarAdministrador(){
        setTitle("Gestión de Usuarios");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        
        crearGUI();
        setVisible(true);
    }        
    private void crearGUI(){
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 20, 100, 25);
        add(lblNombre);
        txtNombre = new JTextField(10);
        txtNombre.setBounds(140, 20, 200, 25);
        add(txtNombre);

        // Apellido
        JLabel lblApellido = new JLabel("Apellido:");
        lblApellido.setBounds(30, 60, 100, 25);
        add(lblApellido);
        txtApellido = new JTextField(10);
        txtApellido.setBounds(140, 60, 200, 25);
        add(txtApellido);
        
        // Cédula
        JLabel lblCedula = new JLabel("Cédula:");
        lblCedula.setBounds(30, 100, 100, 25);
        add(lblCedula);
        txtCedula = new JTextField(10);
        txtCedula.setBounds(140, 100, 200, 25);
        add(txtCedula);
        
        // Clave
        JLabel lblContraseña = new JLabel("Contraseña:");
        lblContraseña.setBounds(30, 140, 100, 25);
        add(lblContraseña);
        txtContraseña = new JPasswordField(10);
        txtContraseña.setBounds(140, 140, 200, 25);
        add(txtContraseña);
                
        // Teléfono
        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setBounds(30, 180, 100, 25);
        add(lblTelefono);
        txtTelefono = new JTextField(10);
        txtTelefono.setBounds(140, 180, 200, 25);
        add(txtTelefono);

         // Botón Agregar
        btnAgregar = new JButton("Agregar");
        btnAgregar.setBounds(140, 220, 100, 30);
        add(btnAgregar);
     
        // Área de resultados
        txtResultados = new JTextArea();
        txtResultados.setBounds(30, 270, 310, 60);
        txtResultados.setEditable(false);
        add(txtResultados);
    }    
}
