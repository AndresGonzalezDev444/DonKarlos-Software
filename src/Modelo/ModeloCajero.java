
package Modelo;

import Conexion.ConectorDB;
import Modelo.FacturaPrototipo;
import java.sql.Timestamp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class ModeloCajero {
    
    public void cargarFacturasPendientes(JTable tablaFacturas) {
        String sql = "SELECT id, fecha, pedido_id, usuario_id, total, mesa_id, nombreCliente, estadoDeFactura FROM factura WHERE estadoDeFactura = 'Pendiente'";

        try (Connection con = ConectorDB.conectar();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            // Modelo para la JTable
            DefaultTableModel modelo = new DefaultTableModel();
            modelo.addColumn("id");
            modelo.addColumn("Fecha");
            modelo.addColumn("Pedido ID");
            modelo.addColumn("Usuario ID");
            modelo.addColumn("Total");
            modelo.addColumn("Mesa ID");
            modelo.addColumn("Cliente");
            modelo.addColumn("Estado");

            // Llenar modelo con los resultados
            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id"),
                    rs.getDate("fecha"),
                    rs.getString("pedido_id"),
                    rs.getInt("usuario_id"),
                    rs.getDouble("total"),
                    rs.getInt("mesa_id"),
                    rs.getString("nombreCliente"),
                    rs.getString("estadoDeFactura")
                };
                modelo.addRow(fila);
            }

            // Asignar modelo a la tabla
            tablaFacturas.setModel(modelo);

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error al cargar facturas pendientes");
        }
    }
    
    public List<DetalleFactura> obtenerDetallesFactura(String codigoPedido) {
    List<DetalleFactura> detalles = new ArrayList<>();

    String sql = """
        SELECT 
            ptd.plato_id,
            pl.nombre AS nombre_plato,
            ptd.cantidad,
            pl.precio,
            (pl.precio * ptd.cantidad) AS subtotal
        FROM factura f
        JOIN pedido_temporal_detalle ptd ON f.pedido_id = ptd.codigo_unico
        JOIN platos pl ON ptd.plato_id = pl.id
        WHERE f.pedido_id = ?
    """;

    try (Connection con = ConectorDB.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setString(1, codigoPedido);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            DetalleFactura df = new DetalleFactura();
            df.setPlatoId(rs.getString("plato_id"));
            df.setNombrePlato(rs.getString("nombre_plato"));
            df.setCantidad(rs.getInt("cantidad"));
            df.setPrecio(rs.getDouble("precio"));
            df.setSubtotal(rs.getDouble("subtotal"));

            detalles.add(df);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return detalles;
}
    public void actualizarEstadoPedido(String codigo, String nuevoEstado) {
    String sql = "UPDATE pedido SET estado = ? WHERE codigo = ?";
    try (Connection con = ConectorDB.conectar();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, nuevoEstado);
        ps.setString(2, codigo);
        ps.executeUpdate();
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

  
}
