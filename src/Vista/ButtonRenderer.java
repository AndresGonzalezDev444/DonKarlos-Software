
package Vista;

import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JTable;

class ButtonRenderer extends JButton implements javax.swing.table.TableCellRenderer {
    public ButtonRenderer() {
        setOpaque(true);
    }

    public Component getTableCellRendererComponent(JTable table, Object value,
        boolean isSelected, boolean hasFocus, int row, int column) {
        setText((value == null) ? "Ver" : value.toString());
        return this;
    }
}

