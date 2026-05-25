
package Modelo;

import Conexion.ConectorDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;

public class ModeloCocinero {
    
    public boolean insertarPedidoTemporal(String codigoPedido, int numeroMesa) {
        String sql = "INSERT INTO pedidoTemporal (codigoPedido, numeroMesa) VALUES (?, ?)";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, codigoPedido);
            stmt.setInt(2, numeroMesa);

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
     public List<PedidoTemporalPrototipo> obtenerPedidosTemporales() {
    List<PedidoTemporalPrototipo> lista = new ArrayList<>();
    String sql = "SELECT DISTINCT codigoPedido, numeroMesa FROM pedidoTemporal";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {  // CORRECTO: se ejecuta aquí

        while (rs.next()) {
            String codigo = rs.getString("codigoPedido");
            int mesa = rs.getInt("numeroMesa");

            PedidoTemporalPrototipo pedido = new PedidoTemporalPrototipo(codigo, mesa);
            lista.add(pedido);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}
     //--------------------sobre carga con parametros---------------
     public List<PedidoTemporalPrototipo> obtenerPedidosTemporales(String codigoFiltro, int mesaFiltro) {
    List<PedidoTemporalPrototipo> lista = new ArrayList<>();
    String sql = "SELECT DISTINCT codigoPedido, numeroMesa FROM pedidoTemporal WHERE codigoPedido = ? AND numeroMesa = ?";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, codigoFiltro);
        stmt.setInt(2, mesaFiltro);

        try (ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                String codigo = rs.getString("codigoPedido");
                int mesa = rs.getInt("numeroMesa");

                PedidoTemporalPrototipo pedido = new PedidoTemporalPrototipo(codigo, mesa);
                lista.add(pedido);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}

     public List<Object[]> obtenerPlatosPorCodigoPedido(String codigoPedido) {
        List<Object[]> platos = new ArrayList<>();

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT nombre_plato, cantidad FROM detalle_pedido WHERE codigo_pedido = ?")) {

            stmt.setString(1, codigoPedido);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("nombre_plato");
                int cantidad = rs.getInt("cantidad");
                platos.add(new Object[]{nombre, cantidad});
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return platos;
    }

    // También puedes tener un método que devuelva el número de mesa si no lo tienes todavía
    public String obtenerNumeroMesaPorPedido(String codigoPedido) {
        String numeroMesa = "";
        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement("SELECT numero_mesa FROM pedidos WHERE codigo_pedido = ?")) {

            stmt.setString(1, codigoPedido);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                numeroMesa = rs.getString("numero_mesa");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return numeroMesa;
    }
    
   public static List<DetallePedidoPrototipo> obtenerDetallesPorCodigo(String codigoUnico) {
    List<DetallePedidoPrototipo> lista = new ArrayList<>();
    String sql = "SELECT platos.nombre, pedido_temporal_detalle.cantidad " +
                "FROM platos " +
                "JOIN pedido_temporal_detalle ON pedido_temporal_detalle.plato_id = platos.id " +
                "WHERE pedido_temporal_detalle.codigo_unico = ?";

    try (PreparedStatement stmt = ConectorDB.conectar().prepareStatement(sql)) {
        stmt.setString(1, codigoUnico);
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            int cantidad = rs.getInt("cantidad");
            String nombre = rs.getString("nombre");
            System.out.println("Nombre: " + nombre + " | Cantidad: " + cantidad); 
            
            lista.add(new DetallePedidoPrototipo(cantidad, nombre));
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return lista;
}
   public boolean insertarPedido(int mesa, String codigo, String estado) {
        String sql = "INSERT INTO pedidosCompletos (numeroDeMesa, codigoDePedido, estadoDePedido) VALUES (?, ?, ?)";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, mesa);
            ps.setString(2, codigo);
            ps.setString(3, estado);
            ps.executeUpdate();

            System.out.println("Pedido insertado.");
            return true;
        } catch (Exception e) {
            System.out.println("Error al insertar pedido: " + e.getMessage());
            return false;
        }
   }
   
   // metodo y consulta para eliminar de la lista de pedidos pendientes en la vistacocinero
public boolean eliminarPedidoTemporal(String codigoPedido, int numeroMesa) {
    String sql = "DELETE FROM pedidoTemporal WHERE codigoPedido = ? AND numeroMesa = ?";

    try (Connection conn = ConectorDB.conectar();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, codigoPedido);
        stmt.setInt(2, numeroMesa);

        return stmt.executeUpdate() > 0;
    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

}


