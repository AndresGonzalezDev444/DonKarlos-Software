
package Controlador;

import Modelo.ModeloLogin;
import Vista.VistaRegistrarAdministrador;
import Modelo.ModeloRegistrarAdministrador;
import Vista.VistaLogin;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

public class ControladorRegistrarAdministrador {
    
    private VistaRegistrarAdministrador vista;
    private ModeloRegistrarAdministrador modelo;
    
    private VistaLogin vistaLogin;
    private ModeloLogin modeloLogin;


    public ControladorRegistrarAdministrador(VistaRegistrarAdministrador vista, ModeloRegistrarAdministrador modelo, VistaLogin vistaLogin) {
        this.vista = vista;
        this.modelo = modelo;
        this.vistaLogin = vistaLogin;
        this.modeloLogin = modeloLogin;

        // Agregamos el listener al botón
        this.vista.btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registrarAdministrador();
            }
        });
    }

    private void registrarAdministrador() {
        // Obtener datos desde la vista
        String nombre = vista.txtNombre.getText().trim();
        String apellido = vista.txtApellido.getText().trim();
        String cedulaTexto = vista.txtCedula.getText().trim();
        String contraseña = vista.txtContraseña.getText().trim();
        String telefono = vista.txtTelefono.getText().trim();

        // Validación básica
        if (nombre.isEmpty() || apellido.isEmpty() || cedulaTexto.isEmpty() || contraseña.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos.", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Convertir cedula a int con manejo de errores
        int cedula;
        try {
            cedula = Integer.parseInt(cedulaTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "La cédula debe ser un número entero.", "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Insertar en la base de datos a través del modelo
        modelo.insertarUsuario(nombre, apellido, cedula, contraseña, telefono);

        // Mostrar mensaje de éxito
        JOptionPane.showMessageDialog(vista, "Administrador registrado correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);

        // Ocultar el botón de registro en la vistaLogin
        vistaLogin.mostrarBotonRegistrarAdministrador(false);

        // Cerrar ventana de registro
        vista.dispose();
    }

}

