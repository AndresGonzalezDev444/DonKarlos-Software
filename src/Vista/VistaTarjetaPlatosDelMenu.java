package Vista;

import Modelo.PlatoPrototipo;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class VistaTarjetaPlatosDelMenu extends JPanel {
    private List<Consumer<PlatoPrototipo>> agregarListeners = new ArrayList<>();
    private List<Consumer<PlatoPrototipo>> eliminarListeners = new ArrayList<>();
    private PlatoPrototipo plato;

    public VistaTarjetaPlatosDelMenu(PlatoPrototipo plato) {
        this.plato = plato;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Color.WHITE);

        TarjetaPlato tarjeta = new TarjetaPlato(plato);

        tarjeta.addAgregarListener(p -> {
            System.out.println("Agregado: " + p.getNombrePlato() + " | Precio: " + p.getPrecio());
            for (Consumer<PlatoPrototipo> listener : agregarListeners) {
                listener.accept(p);
            }
        });

        tarjeta.addEliminarListener(p -> {
            System.out.println("Eliminado: " + p.getNombrePlato() + " | Precio: " + p.getPrecio());
            for (Consumer<PlatoPrototipo> listener : eliminarListeners) {
                listener.accept(p);
            }
        });

        add(tarjeta);
    }

    public void addAgregarListener(Consumer<PlatoPrototipo> listener) {
        agregarListeners.add(listener);
    }

    public void addEliminarListener(Consumer<PlatoPrototipo> listener) {
        eliminarListeners.add(listener);
    }

    private class TarjetaPlato extends JPanel {
        private PlatoPrototipo plato;
        private List<Consumer<PlatoPrototipo>> agregarListeners = new ArrayList<>();
        private List<Consumer<PlatoPrototipo>> eliminarListeners = new ArrayList<>();

        public TarjetaPlato(PlatoPrototipo plato) {
            this.plato = plato;
            setLayout(new GridBagLayout());
            setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
            setBackground(Color.WHITE);
            setPreferredSize(new Dimension(390, 100)); // ancho reducido

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(2, 2, 2, 2);
            gbc.fill = GridBagConstraints.HORIZONTAL;

            JLabel lblImagen = new JLabel();
            lblImagen.setPreferredSize(new Dimension(60, 60));
            try {
                ImageIcon icon = new ImageIcon(plato.getImagen());
                Image img = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                lblImagen.setIcon(new ImageIcon(img));
            } catch (Exception e) {
                lblImagen.setText("IMG");
            }

            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.gridheight = 2;
            gbc.anchor = GridBagConstraints.WEST;
            gbc.insets = new Insets(0, 10, 0, 5);
            add(lblImagen, gbc);

            JLabel lblNombre = new JLabel(plato.getNombrePlato());
            lblNombre.setFont(new Font("Arial", Font.BOLD, 14));
            gbc.gridx = 1;
            gbc.gridy = 0;
            gbc.gridheight = 1;
            gbc.weightx = 0.6;
            gbc.anchor = GridBagConstraints.WEST;
            add(lblNombre, gbc);

            JLabel lblPrecio = new JLabel(String.format("Precio: $%,d", plato.getPrecio()));
            lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
            JPanel panelPrecio = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
            panelPrecio.setOpaque(false);
            panelPrecio.add(lblPrecio);
            gbc.gridx = 2;
            gbc.gridy = 0;
            gbc.weightx = 0.4;
            gbc.insets = new Insets(0, 0, 0, 10);
            gbc.anchor = GridBagConstraints.EAST;
            add(panelPrecio, gbc);

            JTextArea txtDescripcion = new JTextArea(plato.getDescripcion());
            txtDescripcion.setWrapStyleWord(true);
            txtDescripcion.setLineWrap(true);
            txtDescripcion.setEditable(false);
            txtDescripcion.setOpaque(false);
            txtDescripcion.setFont(new Font("Arial", Font.PLAIN, 12));
            txtDescripcion.setPreferredSize(new Dimension(180, 30));
            gbc.gridx = 1;
            gbc.gridy = 1;
            gbc.weightx = 0.6;
            gbc.insets = new Insets(0, 5, 0, 0);
            gbc.anchor = GridBagConstraints.WEST;
            add(txtDescripcion, gbc);

            JButton btnAgregar = new JButton("Agregar");
            JButton btnEliminar = new JButton("Eliminar");
            btnAgregar.setPreferredSize(new Dimension(80, 25));
            btnEliminar.setPreferredSize(new Dimension(80, 25));
            JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 0));
            panelBotones.setOpaque(false);
            panelBotones.add(btnAgregar);
            panelBotones.add(btnEliminar);
            gbc.gridx = 2;
            gbc.gridy = 1;
            gbc.weightx = 0.4;
            gbc.insets = new Insets(0, 0, 0, 10);
            gbc.anchor = GridBagConstraints.EAST;
            add(panelBotones, gbc);

            btnAgregar.addActionListener(e -> notifyAgregarListeners(plato));
            btnEliminar.addActionListener(e -> notifyEliminarListeners(plato));
        }

        public void addAgregarListener(Consumer<PlatoPrototipo> listener) {
            agregarListeners.add(listener);
        }

        public void addEliminarListener(Consumer<PlatoPrototipo> listener) {
            eliminarListeners.add(listener);
        }

        private void notifyAgregarListeners(PlatoPrototipo p) {
            for (Consumer<PlatoPrototipo> listener : agregarListeners) {
                listener.accept(p);
            }
        }

        private void notifyEliminarListeners(PlatoPrototipo p) {
            for (Consumer<PlatoPrototipo> listener : eliminarListeners) {
                listener.accept(p);
            }
        }
    }
}
