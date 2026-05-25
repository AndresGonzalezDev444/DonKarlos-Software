
package Vista;

//-----MAIN CLASS PERMITE EJECUTAR EL PRINCIPIO DEL PROGRAMA-------

import Conexion.ConectorDB;
import Controlador.ControladorLogin;
import Modelo.ModeloLogin;

public class MainClass {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            VistaLogin vistaLogin = new VistaLogin(); // Login primero
            ModeloLogin modeloLogin = new ModeloLogin();
            ControladorLogin controlador = new ControladorLogin(vistaLogin, modeloLogin);

            vistaLogin.setVisible(true); // Solo el login al inicio
        });
    }
}



