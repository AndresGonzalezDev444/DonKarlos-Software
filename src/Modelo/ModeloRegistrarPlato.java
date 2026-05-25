
package Modelo;

import Conexion.ConectorDB;
import static Conexion.ConectorDB.conectar;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.ResultSet;
import java.sql.SQLException;
import Modelo.PlatoPrototipo;
import java.util.ArrayList;

public class ModeloRegistrarPlato {
   
    public boolean insertarPlato(String id, String nombre, int precio, String descripcion, String categoria, boolean disponible, boolean estado, String imagen) {
        if (existeId(id)) {
            JOptionPane.showMessageDialog(null, "ID ya existe. No puede repetir.", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        String sql = "INSERT INTO platos (id, nombre, precio, descripcion, categoria, disponible, estado, imagen) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = (Connection) ConectorDB.conectar(); PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.setString(2, nombre);
            pstmt.setInt(3, precio);
            pstmt.setString(4, descripcion);
            pstmt.setString(5, categoria);
            pstmt.setBoolean(6, disponible);
            pstmt.setBoolean(7, estado);
            pstmt.setString(8, imagen); // O usa null si no hay imagen

            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
        //--------VALIDAR SI YA EXISTE ESTE PLATO POR ID-------------
        public boolean existeId(String id) {
            String sql = "SELECT 1 FROM platos WHERE id = ?";
            try (Connection con = ConectorDB.conectar();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, id);
                return ps.executeQuery().next(); // Si hay resultado, existe
            } catch (Exception e) {
                System.out.println("Error, cédula ya existe: " + e.getMessage());
                return false;
            }
        }
        //----------------------FILTRAR PLATOS POR CATEGORIA--------
        public ResultSet obtenerPlatosPorCategoria(String categoria) {
            ResultSet rs = null;
            try {
                Connection con = ConectorDB.conectar();
                PreparedStatement stmt;
                String sql;

                if (categoria.equals("Todos")) {
                    sql = "SELECT id, nombre, precio, descripcion, categoria, disponible, estado FROM platos ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                } else if (categoria.equals("Inactivos")) {
                    sql = "SELECT id, nombre, precio, descripcion, categoria, disponible, estado FROM platos WHERE estado = ? ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                    stmt.setInt(1, 0); // Cambié aquí: es 0 para Inactivo
                } else {
                    sql = "SELECT id, nombre, precio, descripcion, categoria, disponible, estado FROM platos WHERE categoria = ? ORDER BY nombre ASC";
                    stmt = con.prepareStatement(sql);
                    stmt.setString(1, categoria);
                }

                rs = stmt.executeQuery();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return rs;
        }
        //---------------------------BUSCADOR POR ID-------------
        public PlatoPrototipo buscarPorId(String id) {
               
                try (Connection conn = ConectorDB.conectar();) {
                    String sql = "SELECT * FROM platos WHERE id = ?";
                    PreparedStatement stmtp = conn.prepareStatement(sql);
                    stmtp.setString (1, id);
                    ResultSet rst = stmtp.executeQuery();

                    if (rst.next()) {
                        PlatoPrototipo plato = new PlatoPrototipo();
                        plato.setId(rst.getString ("id"));
                        plato.setNombre(rst.getString("nombre"));
                        plato.setPrecio(rst.getInt("precio"));
                        plato.setDescripcion(rst.getString("descripcion"));
                        plato.setCategoria(rst.getString("categoria"));
                        plato.setDisponible(rst.getBoolean("disponible"));
                        plato.setEstado(rst.getBoolean("estado"));
                        plato.setImagen(rst.getString("imagen"));
                        
                        String rutaImagen = rst.getString("imagen");
                        System.out.println("📷 Ruta de imagen obtenida modeloRegistarPlato: " + rutaImagen); // ← Aquí lo imprimes
                        plato.setImagen(rutaImagen);
                        
                        return plato;
                    }
                } catch (SQLException e) {
                    e.printStackTrace();
                }
                return null; // Plato no encontrado
            }
        public boolean disponiblePlato(String  id) {
            String sql = "UPDATE platos SET disponible = false WHERE id = ?";

            try (Connection conn = ConectorDB.conectar();
                 PreparedStatement desactivar = conn.prepareStatement(sql)) {

                desactivar.setString (1, id);
                int filas = desactivar.executeUpdate();
                return filas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
        }

        public boolean desactivarPlato(String  id) {
            String sql = "UPDATE platos SET estado = false WHERE id = ?";

            try (Connection conn = ConectorDB.conectar();
                 PreparedStatement desactivar = conn.prepareStatement(sql)) {

                desactivar.setString (1, id);
                int filas = desactivar.executeUpdate();
                return filas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
        }

    
         //-------------ACTUALIZAR PLATO---------
       public boolean actualizarPlato(PlatoPrototipo plato) {
            boolean actualizado = false;
            System.out.println("Verificando si existe el plato con id: " + plato.getId());

            String sql = "UPDATE platos SET nombre = ?, precio = ?, descripcion = ?, categoria = ?, disponible = ?, estado = ?, imagen = ? WHERE id = ?";
            
            try (Connection con = ConectorDB.conectar();
                 PreparedStatement actualizar = con.prepareStatement(sql)) {

                // Orden correcto según los parámetros del SQL 
                actualizar.setString(1, plato.getNombrePlato());
                actualizar.setInt(2, plato.getPrecio());
                actualizar.setString(3, plato.getDescripcion());
                actualizar.setString(4, plato.getCategoria());
                actualizar.setBoolean(5, plato.getDisponible());
                actualizar.setBoolean(6, plato.getEstado());
                actualizar.setString(7, plato.getImagen());
                actualizar.setString (8, plato.getId());

                int filasAfectadas = actualizar.executeUpdate();
                actualizado = filasAfectadas > 0;

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return actualizado;
        }
       //------------------------------datos para llenar tarjetas-------------------
       public static ArrayList<PlatoPrototipo> obtenerTodosLosPlatos() {
            ArrayList<PlatoPrototipo> productos = new ArrayList<>();

            String sql = "SELECT id, nombre, descripcion, precio, imagen, categoria FROM platos";
            try (Connection conn = (Connection) ConectorDB.conectar();
                 PreparedStatement stmt = conn.prepareStatement(sql)) {

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    PlatoPrototipo p = new PlatoPrototipo(
                        rs.getString ("id"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getInt("precio"),
                        rs.getString("imagen"),
                        rs.getString("categoria")
                    );
                    productos.add(p);
                }

            } catch (SQLException e) {
                e.printStackTrace();
            }

            return productos;
        }

        public ArrayList<PlatoPrototipo> obtenerProductosPorCategoria(String categoria) {
        ArrayList<PlatoPrototipo> productos = new ArrayList<>();

        String sql = "SELECT id, nombre, descripcion, precio, imagen, categoria FROM platos WHERE categoria = ?";
        try (Connection conn = conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, categoria);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                PlatoPrototipo p = new PlatoPrototipo(
                    rs.getString ("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion"),
                    rs.getInt("precio"),
                    rs.getString("imagen"),
                    rs.getString("categoria")
                );
                productos.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return productos;
    }
        public ArrayList<PlatoPrototipo> obtenerPlatosDelMenu() {
            ArrayList<PlatoPrototipo> platos = new ArrayList<>();
            try {
                Connection conn = conectar(); // Asegúrate de tener esta clase
                String sql = "SELECT nombre, precio FROM platos";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    String nombre = rs.getString("nombre");
                    int precio = rs.getInt("precio");
                    platos.add(new PlatoPrototipo(nombre, precio)); // Asegúrate de tener un constructor Plato(String, double)
                }
                rs.close();
                stmt.close();
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
            return platos;
        }
}


