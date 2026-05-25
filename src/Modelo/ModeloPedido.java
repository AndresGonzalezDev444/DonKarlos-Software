
package Modelo;

import Conexion.ConectorDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class ModeloPedido {
   /* public int insertarPedido(PedidoPrototipo pedido) {
        
        int idGenerado = -1;

        String sql = "INSERT INTO pedido (id_cliente, estado, mesa_id, fecha) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConectorDB.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            if (pedido.getIdCliente() != null) {
                stmt.setInt(1, pedido.getIdCliente());
            } else {
                stmt.setNull(1, Types.INTEGER);
            }

            stmt.setString(2, pedido.getEstado());
            stmt.setInt(3, pedido.getMesaId());
            stmt.setTimestamp(4, Timestamp.valueOf(pedido.getFecha()));

            int rows = stmt.executeUpdate();

            if (rows > 0) {
                ResultSet rs = stmt.getGeneratedKeys();
                if (rs.next()) {
                    idGenerado = rs.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return idGenerado;
    }*/
    //----------------------------------------------
    public String crearPedidoTemporal(int mesaId, String codigoPedido, int total) {
    Connection con = ConectorDB.conectar();

    if (con == null) {
        System.out.println("❌ La conexión es null");
        return null;
    }

    System.out.println("👉 Insertando en pedidotemporal - Mesa: " + mesaId + ", Código: " + codigoPedido + ", Total: " + total);

    try {
        String sql = "INSERT INTO pedidotemporal (numeroMesa, codigoPedido, total) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, mesaId);
        ps.setString(2, codigoPedido);
        ps.setInt(3, total);

        int filas = ps.executeUpdate();
        ps.close();

        if (filas > 0) {
            System.out.println("✔ Pedido insertado correctamente");
            return codigoPedido;
        } else {
            System.out.println("❌ No se insertó ningún pedido");
        }

    } catch (SQLException e) {
        System.out.println("❌ Error SQL al insertar pedido temporal:");
        e.printStackTrace();
    }

    return null;
}

    public boolean existePedidoTemporal(String codigoPedido) {
    Connection con = ConectorDB.conectar();
    try {
        String sql = "SELECT 1 FROM pedidotemporal WHERE codigoPedido = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, codigoPedido);
        ResultSet rs = ps.executeQuery();

        boolean existe = rs.next();
        rs.close();
        ps.close();
        return existe;

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false;
}

    public boolean actualizarTotalPedidoTemporal(String codigoPedido, int nuevoTotal) {
    Connection con = ConectorDB.conectar();

    try {
        String sql = "UPDATE pedidotemporal SET total = ? WHERE codigoPedido = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, nuevoTotal);
        ps.setString(2, codigoPedido);

        int filasActualizadas = ps.executeUpdate();
        ps.close();

        return filasActualizadas > 0; // true si se actualizó al menos 1 fila

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return false; // Error o no se actualizó
}

    public static boolean agregarPlatoAPedidoTemporal(String codigoPedido, String platoId, int cantidad) {
        boolean exito = false;
        Connection con = ConectorDB.conectar();

        try {
            String sql = "INSERT INTO pedido_temporal_detalle (codigo_unico, plato_id, cantidad) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, codigoPedido);
            ps.setString(2, platoId);
            ps.setInt(3, cantidad);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                exito = true;
            }

            ps.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return exito;
    }
    public String generarCodigoPedido() {
    String codigo = "PED-001";
    Connection con = ConectorDB.conectar();

    try {
    String sqlUltimo = "SELECT codigoPedido FROM pedidotemporal ORDER BY id DESC LIMIT 1";
    PreparedStatement psUltimo = con.prepareStatement(sqlUltimo);
    ResultSet rsUltimo = psUltimo.executeQuery();

    int numero = 0;
    if (rsUltimo.next()) {
        String ultimoCodigo = rsUltimo.getString("codigoPedido");

        if (ultimoCodigo != null && ultimoCodigo.contains("-")) {
            String[] partes = ultimoCodigo.split("-");
            if (partes.length == 2) {
                try {
                    numero = Integer.parseInt(partes[1]);
                } catch (NumberFormatException e) {
                    System.out.println("Error al convertir a número: " + partes[1]);
                    numero = 0; // usar 0 si ocurre error
                }
            }
        }
    }

    rsUltimo.close();
    psUltimo.close();

    // Continúa generando el nuevo código:
    boolean existe;
    do {
        numero++;
        codigo = String.format("PED-%03d", numero);

        String sqlVerificar = "SELECT COUNT(*) FROM pedidotemporal WHERE codigoPedido = ?";
        PreparedStatement psVerificar = con.prepareStatement(sqlVerificar);
        psVerificar.setString(1, codigo);
        ResultSet rsVerificar = psVerificar.executeQuery();
        rsVerificar.next();
        existe = rsVerificar.getInt(1) > 0;

        rsVerificar.close();
        psVerificar.close();
    } while (existe);

} catch (SQLException e) {
    e.printStackTrace();
}

    return codigo;
}

    
    /*public List<DetallePedidoPrototipo> obtenerDetallesPedido(String codigoPedido) {
    List<DetallePedidoPrototipo> detalles = new ArrayList<>();
    Connection con = ConectorDB.conectar();

    try {
        String sql = "SELECT d.plato_id, p.nombre, d.cantidad, p.precio " +
                     "FROM pedido_temporal_detalle d " +
                     "JOIN plato p ON d.plato_id = p.id " +
                     "WHERE d.codigo_unico = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, codigoPedido);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            DetallePedidoPrototipo detalle = new DetallePedidoPrototipo(cantidad, nombre);
            detalle.setPlatoId(rs.getInt("plato_id"));
            detalle.setNombre(rs.getString("nombre"));
            detalle.setCantidad(rs.getInt("cantidad"));
            detalle.setPrecio(rs.getInt("precio"));

            detalles.add(detalle);
        }

        rs.close();
        ps.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }

    return detalles;
}*/
    /*public List<DetallePedido> obtenerDetallePedido(String codigoPedido) {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = "SELECT nombre_plato, cantidad, precio FROM detalle_pedido WHERE codigo_pedido = ?";

        try (Connection con = ConexionBD.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, codigoPedido);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String nombre = rs.getString("nombre_plato");
                int cantidad = rs.getInt("cantidad");
                double precio = rs.getDouble("precio");

                lista.add(new DetallePedido(nombre, cantidad, precio));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }*/



}
