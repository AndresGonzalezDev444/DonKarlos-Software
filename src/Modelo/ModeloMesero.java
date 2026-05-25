
package Modelo;

import Conexion.ConectorDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.List;
import java.util.ArrayList;

public class ModeloMesero {
    
   public List<Object[]> obtenerPedidosListos() {
    List<Object[]> pedidos = new ArrayList<>();

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(
             "SELECT numerodemesa, codigodepedido, estadodepedido FROM pedidoscompletos WHERE estadodepedido = 'Listo'"
         );
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            int mesa = rs.getInt("numerodemesa");
            String codigo = rs.getString("codigodepedido");
            String estado = rs.getString("estadodepedido");

            pedidos.add(new Object[]{mesa, codigo, estado});
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return pedidos;
}
   public boolean actualizarEstadoPedidoCompleto(String codigoPedido, String nuevoEstado) {
    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(
             "UPDATE pedidoscompletos SET estadodepedido = ? WHERE codigodepedido = ?")
    ) {
        stmt.setString(1, nuevoEstado);
        stmt.setString(2, codigoPedido);

        int filas = stmt.executeUpdate();
        return filas > 0;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}


    public void actualizarEstadoPedido(String codigoPedido, String nuevoEstado) {
        String sql = "UPDATE pedido SET estado = ? WHERE codigo = ?";

        try (Connection conn = ConectorDB.conectar(); 
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nuevoEstado);
            stmt.setString(2, codigoPedido);

            int filasActualizadas = stmt.executeUpdate();
            System.out.println("Filas actualizadas: " + filasActualizadas);

        } catch (SQLException e) {
            System.err.println("Error al actualizar estado del pedido: " + e.getMessage());
        }
    }
    //-------------CREAR REGISTROS DE FACTURA--------------------
    public boolean registrarFactura(FacturaPrototipo factura) {
    String sql = "INSERT INTO factura (pedido_id, usuario_id, total, mesa_id, nombreCliente, estadoDeFactura) VALUES (?, ?, ?, ?, ?, ?)";
    
    
    try (Connection con = ConectorDB.conectar();
         PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, factura.getCodigoPedido());
        stmt.setInt(2, factura.getCedulaId()); // ✅ corregido
        stmt.setDouble(3, factura.getTotal());
        stmt.setInt(4, factura.getMesa());
        stmt.setString(5, factura.getNombreCliente());
        
        stmt.setString(6, factura.getEstado());

        stmt.executeUpdate(); // ✅ solo una vez
        return true;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    //------------------------
    public String obtenerNombrePorCedula(int cedulaID) {
    String nombre = null;
    String sql = "SELECT nombre FROM usuarios WHERE idCedula = ?";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, cedulaID);  // CORRECTO: usas setInt porque cedulaID es int
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            nombre = rs.getString("nombre"); // CORRECTO: nombre es texto
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return nombre;
}
}




    

