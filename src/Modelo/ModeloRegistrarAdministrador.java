
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import Conexion.ConectorDB;

public class ModeloRegistrarAdministrador  {

    public void insertarUsuario(String nombre, String apellido, int cedula, String contraseña, String telefono) {
        Connection con = ConectorDB.conectar();
        try {
            String sql = "INSERT INTO administrador (nombre, apellido, cedula, contraseña, telefono) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setInt(3, cedula);
            ps.setString(4, contraseña);
            ps.setString(5, telefono);
            ps.executeUpdate();
            System.out.println("Administrador insertado");
        } catch (Exception e) {
            System.out.println("Error al insertar: " + e.getMessage());
        }
    }
}
