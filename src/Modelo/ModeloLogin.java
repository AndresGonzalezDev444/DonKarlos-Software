
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import Conexion.ConectorDB;

public class ModeloLogin {

    public boolean existeAdministrador() {
    boolean existe = false;

    try {
        Connection conn = ConectorDB.conectar();
        String sql = "SELECT * FROM administrador LIMIT 1"; // Solo importa si hay al menos uno
        PreparedStatement stmt = conn.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            existe = true; // Hay al menos un administrador
        }

        rs.close();
        stmt.close();
        conn.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return existe;
}




    // Este método solo valida si el administrador existe
    public boolean validarLogin(String nombre, String contraseña) {
        return obtenerTipoUsuario(nombre, contraseña) != null;
    }

    // Devuelve el tipo de usuario: administrador, mesero, cajero, cocinero o cliente
    public String obtenerTipoUsuario(String nombre, String contraseña) {
        String tipoUsuario = null;

        // Primero consulta la tabla administrador
        String sqlAdmin = "SELECT * FROM administrador WHERE nombre = ? AND contraseña = ?";
        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlAdmin)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contraseña);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return "administrador";
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Luego consulta la tabla usuarios
        String sqlUsuario = "SELECT estado, rol FROM usuarios WHERE nombre = ? AND contraseña = ?";
        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sqlUsuario)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contraseña);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                int estado = rs.getInt("estado");
                if (estado == 0) {
                    return "inactivo";  // nuevo estado a manejar
                }else{
                return rs.getString("rol").toLowerCase(); // mesero, cajero, etc.
            }}

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
    //----------------------metodo para obtener id mesero y agrgarlo a pedido---------
    public int obtenerIdUsuario(String nombre, String contraseña) {
        String sql = "SELECT idCedula FROM usuarios WHERE nombre = ? AND contraseña = ?";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nombre);
            stmt.setString(2, contraseña);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("idCedula");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return -1; // Retorna -1 si no encuentra el usuario
    }

}

