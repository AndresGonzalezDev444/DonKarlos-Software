
package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class VistaFactura extends JFrame {

    private JLabel lblCodigo, lblFecha, lblCliente, lblCedula, lblMesa, lblTotal;
    private JTable tablaDetalles;
    private DefaultTableModel modeloTabla;
    private JButton btnCerrar, btnImprimir;

    public VistaFactura(String codigo, String nombreCliente, String cedula, String numeroMesa, String total, Object[][] detalles) {
        setTitle("Factura del Pedido");
        setSize(600, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(6, 1));
        panelDatos.setBorder(BorderFactory.createTitledBorder("Datos del Pedido"));

        lblCodigo = new JLabel("Código: " + codigo);
        lblFecha = new JLabel("Fecha: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")));
        lblCliente = new JLabel("Cliente: " + nombreCliente);
        lblCedula = new JLabel("Cédula: " + cedula);
        lblMesa = new JLabel("Mesa: " + numeroMesa);
        lblTotal = new JLabel("TOTAL: $" + total);

        panelDatos.add(lblCodigo);
        panelDatos.add(lblFecha);
        panelDatos.add(lblCliente);
        panelDatos.add(lblCedula);
        panelDatos.add(lblMesa);
        panelDatos.add(lblTotal);

        add(panelDatos, BorderLayout.NORTH);

        // Tabla de detalles
        String[] columnas = {"Nombre del Plato", "Cantidad", "Precio Unitario", "Subtotal"};
        modeloTabla = new DefaultTableModel(detalles, columnas);
        tablaDetalles = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tablaDetalles);
        scroll.setBorder(BorderFactory.createTitledBorder("Detalle del Pedido"));
        add(scroll, BorderLayout.CENTER);

        // Botones
        JPanel panelBotones = new JPanel();
        btnCerrar = new JButton("Cerrar");
        btnImprimir = new JButton("Imprimir");

        panelBotones.add(btnImprimir);
        panelBotones.add(btnCerrar);
        add(panelBotones, BorderLayout.SOUTH);

        // Acción cerrar
        btnCerrar.addActionListener(e -> dispose());

        setVisible(true);
    }
}

