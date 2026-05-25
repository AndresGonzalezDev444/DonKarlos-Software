package Modelo;

import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import Conexion.ConectorDB;




public class ModeloRegistrarUsuario {
        public boolean insertarUsuario(String nombre, String apellido, int idCedula, String telefono, String contraseña, String rol) {
            if (existeCedula(idCedula)) {
                JOptionPane.showMessageDialog(null, "Error: La cédula ya existe en la base de datos.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            if (existeContraseña(contraseña)) {
                JOptionPane.showMessageDialog(null, "Error: La contraseña ya existe en la base de datos.", "Error de Registro", JOptionPane.ERROR_MESSAGE);
                return false;
            }
            Connection con = (Connection) ConectorDB.conectar();
        try {
            String sql = "INSERT INTO usuarios (nombre, apellido, idCedula, telefono, contraseña, rol) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement usua;
            usua = con.prepareStatement(sql);
            usua.setString(1, nombre);
            usua.setString(2, apellido);
            usua.setInt(3, idCedula);
            usua.setString(4, telefono);
            usua.setString(5, contraseña);
            usua.setString(6, rol);
            
            usua.executeUpdate();
            return true; // si tubo exito
            //System.out.println("Usuario insertado");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al insertar el usuario: " + e.getMessage(), "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }  
        //--------VALIDAR SI YA EXISTE ESTA CEDULA-------------
        public boolean existeCedula(int idCedula) {
            String sql = "SELECT 1 FROM usuarios WHERE idCedula = ?";
            try (Connection con = ConectorDB.conectar();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, idCedula);
                return ps.executeQuery().next(); // Si hay resultado, existe
            } catch (Exception e) {
                System.out.println("Error, cédula ya existe: " + e.getMessage());
                return false;
            }
        }
        //--------VALIDAR SI YA EXISTE ESTA contraeña-----------
        public boolean existeContraseña(String contraeña) {
            String sql = "SELECT 1 FROM usuarios WHERE contraseña = ?";
            try (Connection con = ConectorDB.conectar();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, contraeña);
                return ps.executeQuery().next(); // Si hay resultado, existe
            } catch (Exception e) {
                System.out.println("Error, contraseña ya existe: " + e.getMessage());
                return false;
            }
        }
        // Este método devuelve un ResultSet
        public ResultSet obtenerUsuariosPorCategoria(String categoria) {
            ResultSet rs = null;
            try {
                Connection con = ConectorDB.conectar();
                PreparedStatement stmt;
                String sql;
                //esta linea "CASE WHEN estado = 1 THEN 'Activo' ELSE 'Inactivo' END AS estado " es para cambiar 
                //el estado que es buleano de 1 a activi y de 0 a inactivo
                if (categoria.equals("Todos")) {
                    sql = "SELECT idCedula, nombre, apellido, telefono, rol, " +
                          "CASE WHEN estado = 1 THEN 'Activo' ELSE 'Inactivo' END AS estado " +
                          "FROM usuarios ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                } else if (categoria.equals("Inactivos")) {
                    sql = "SELECT idCedula, nombre, apellido, telefono, rol, " +
                          "CASE WHEN estado = 1 THEN 'Activo' ELSE 'Inactivo' END AS estado " +
                          "FROM usuarios WHERE estado = ? ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                    stmt.setInt(1, 0);
                } else {
                    sql = "SELECT idCedula, nombre, apellido, telefono, rol, " +
                          "CASE WHEN estado = 1 THEN 'Activo' ELSE 'Inactivo' END AS estado " +
                          "FROM usuarios WHERE rol = ? ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                    stmt.setString(1, categoria);
                }

                rs = stmt.executeQuery();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return rs;
        }


        public UsuarioPrototipo buscarPorCedula(int idCedula) {
               
                try (Connection conn = ConectorDB.conectar();) {
                    String sql = "SELECT * FROM usuarios WHERE idCedula = ?";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setInt(1, idCedula);
                    ResultSet rs = stmt.executeQuery();

                    if (rs.next()) {
                        UsuarioPrototipo usuario = new UsuarioPrototipo();
                        usuario.setRol(rs.getString("rol"));
                        usuario.setCedula(rs.getInt("idCedula"));
                        usuario.setNombre(rs.getString("nombre"));
                        usuario.setApellido(rs.getString("apellido"));
                        usuario.setTelefono(rs.getString("telefono"));
                        usuario.setContrasena(rs.getString("contraseña"));
                        usuario.setEstado(rs.getBoolean("estado"));
                        return usuario;
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                return null; // Usuario no encontrado
            }
        public boolean desactivarUsuario(int idCedula) {
            String sql = "UPDATE usuarios SET estado = false WHERE idCedula = ?";

            try (Connection conn = ConectorDB.conectar();
                 PreparedStatement desactivar = conn.prepareStatement(sql)) {

                desactivar.setInt(1, idCedula);
                int filas = desactivar.executeUpdate();
                return filas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
        }
        public boolean activarUsuario(int idCedula) {
            String sql = "UPDATE usuarios SET estado = true WHERE idCedula = ?";

            try (Connection conn = ConectorDB.conectar();
                 PreparedStatement activar = conn.prepareStatement(sql)) {

                activar.setInt(1, idCedula);
                int filas = activar.executeUpdate();
                return filas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
        }

        //-------------ACTUALIZAR USUARIO---------
       public boolean actualizarUsuario(UsuarioPrototipo usuario) {
            boolean actualizado = false;
            System.out.println("Verificando si existe el usuario con cédula: " + usuario.getCedula());

            String sql = "UPDATE usuarios SET nombre = ?, apellido = ?, contraseña = ?, telefono = ?, rol = ?, estado = ? WHERE idCedula= ?";

            try (Connection con = ConectorDB.conectar();
                 PreparedStatement actualizar = con.prepareStatement(sql)) {

                // Orden correcto según los parámetros del SQL
                actualizar.setString(1, usuario.getNombre());
                actualizar.setString(2, usuario.getApellido());
                actualizar.setString(3, usuario.getContrasena());
                actualizar.setString(4, usuario.getTelefono());
                actualizar.setString(5, usuario.getRol());
                actualizar.setBoolean(6, usuario.getEstado());
                actualizar.setInt(7, usuario.getCedula());  // Cedula va en el WHERE al final

                int filasAfectadas = actualizar.executeUpdate();
                actualizado = filasAfectadas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return actualizado;
        }
}
