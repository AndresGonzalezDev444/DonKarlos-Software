
package Modelo;

import Conexion.ConectorDB;
import com.mysql.cj.xdevapi.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;


public class ModeloInventario {
    
    public List<ProductoCadenaID> obtenerTodosLosProductos() {
    List<ProductoCadenaID> lista = new ArrayList<>();
    String sql = "SELECT id, nombre, precio FROM platos WHERE categoria = 'bebidas'";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            String id = rs.getString("id"); // ← corregido
            String nombre = rs.getString("nombre");
            double precio = rs.getDouble("precio");
            int cantidad = 0; // Valor por defecto si no hay columna cantidad

            lista.add(new ProductoCadenaID(id, nombre, cantidad, precio));
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}


}
