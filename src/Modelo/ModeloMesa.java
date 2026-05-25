
package Modelo;

import Conexion.ConectorDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;




public class ModeloMesa {
    
    //metodo para asegurarnos de no repetir numero de mesa
    public boolean mesaExiste(int numeroMesa) {
    String sql = "SELECT 1 FROM mesa WHERE numero = ?";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, numeroMesa);
        ResultSet rs = stmt.executeQuery();

        return rs.next(); // Si hay resultado, ya existe

    } catch (SQLException e) {
        e.printStackTrace();
        return false; // O puedes lanzar una excepción si prefieres
    }
}

    public boolean registrarMesa(int numeroMesa, String estado) {
        if (mesaExiste(numeroMesa)) {
            System.out.println("La mesa ya existe.");
            return false; // Ya existe, no insertamos
        }

        String sql = "INSERT INTO mesa (numero, estado) VALUES (?, ?)";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, numeroMesa);
            stmt.setString(2, estado);

            int filasInsertadas = stmt.executeUpdate();
            return filasInsertadas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public List<MesaPrototipo> obtenerTodasLasMesas() {
        List<MesaPrototipo> lista = new ArrayList<>();
        String sql = "SELECT numero, estado FROM mesa";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int numero = rs.getInt("numero");
                String estado = rs.getString("estado");
                lista.add(new MesaPrototipo(numero, estado));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }
    public boolean actualizarEstadoMesa(int numeroMesa, String nuevoEstado) {
    String sql = "UPDATE mesa SET estado = ? WHERE numero = ?";
    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, nuevoEstado);
        stmt.setInt(2, numeroMesa);

        int filasActualizadas = stmt.executeUpdate();
        return filasActualizadas > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
    }
    
}

