
package Vista;

import Modelo.DetallePedidoPrototipo;
import Modelo.ModeloCocinero;
import java.awt.Component;
import java.util.List;
import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JTable;

class ButtonEditor extends DefaultCellEditor {
    private JButton button;
    private String label;
    private boolean isPushed;
    private int selectedRow;

    public ButtonEditor(JCheckBox checkBox) {
        super(checkBox);
        button = new JButton("Ver");
        button.setOpaque(true);
        button.addActionListener(e -> fireEditingStopped());
    }

    public Component getTableCellEditorComponent(JTable table, Object value,
        boolean isSelected, int row, int column) {
        selectedRow = row;
        label = (value == null) ? "Ver" : value.toString();
        button.setText(label);
        isPushed = true;
        return button;
    }

    /*public Object getCellEditorValue() {
        if (isPushed) {
            // Obtener valores de la fila
            String mesa = modeloTablaPedidos.getValueAt(selectedRow, 0).toString();
            String codigo = modeloTablaPedidos.getValueAt(selectedRow, 1).toString();

            mostrarDetallePedido(mesa, codigo);
            List<DetallePedidoPrototipo> detalles = ModeloCocinero.obtenerDetallesPorCodigo(codigo);
            mostrarDetalleEnTabla(detalles);
        }
        isPushed = false;
        return label;
    }*/
}
