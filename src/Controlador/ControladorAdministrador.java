package Controlador;

import Modelo.ModeloRegistrarPlato;
import Modelo.ModeloRegistrarUsuario;
import Modelo.PlatoPrototipo;
import Modelo.ProductosPrototipo;
import Modelo.UsuarioPrototipo;
import Modelo.ModeloInventario;
import Modelo.ProductoCadenaID;
import Vista.VistaAdministrador;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;


public class ControladorAdministrador {
    private PlatoPrototipo crearPlato;
    private VistaAdministrador vista;
    private ModeloRegistrarUsuario MoReUs;
    private UsuarioPrototipo mosUsuario;
    
    private ModeloRegistrarPlato modRegPlato ;
    private ModeloInventario modeloInventario;
  
    
    private boolean isUpdatingEstado = false;



    public ControladorAdministrador(VistaAdministrador vista) {
        this.vista = vista;
        this.MoReUs = new ModeloRegistrarUsuario(); // Crear instancia del modelo aquí par no colocar como parametro ya que causa conflicto en controladorLogin
        this.modRegPlato = new ModeloRegistrarPlato();
        iniciarControl();
        this.mosUsuario = new UsuarioPrototipo();
        this.crearPlato = new PlatoPrototipo();
        this.modeloInventario = new ModeloInventario();
        System.out.println("VistaAdministrador ha sido recibida correctamente en el Controlador.");
    }
    
    private void iniciarControl() {
        vista.getBtnUsuarios().addActionListener(e -> mostrarPanel("usuarios"));
        //filtrarUsuariosPorDefecto();
   
        vista.getBtnPlatos().addActionListener(e -> {
            System.out.println("Botón Platos presionado");
            mostrarPanel("Platos");
                });
        vista.getCerrar().addActionListener(e -> vista.dispose());
            //mostrarPanel("platos"); }
        vista.getBtnInventario().addActionListener(e -> mostrarPanel("inventario"));
        vista.getBtnReportes().addActionListener(e -> mostrarPanel("reportes"));
        vista.getBtnEditarAdministrador().addActionListener(e -> mostrarPanel("editarAdmin"));
        
        vista.getBtnRegisUsuario().addActionListener(e -> mostrarPanel("Registrar"));
        
        vista.getBtnRegisPlato().addActionListener(e -> mostrarPanel("RegisPlatos"));

        
        vista.getBtnRegistrar().addActionListener(e -> crearUsuario());
        
        vista.getComboCategorias().addActionListener(e -> filtrarUsuarios());
        
        vista.getBtnBuscar().addActionListener(e -> buscarUsuario());
        
        vista.getBtnEliminar().addActionListener(e -> eliminarUsuario());
        
        vista.getBtnActualizar().addActionListener(e -> actualizarUsuario());
        
        vista.getChkEstadoActivoInactivo().addItemListener(e -> checkboxUsuarioActivoInactivo());
        
        vista.getBtnRegistrarPlato().addActionListener(e -> crearPlatoRegistrar());
        
        vista.getBtnImagenPlato().addActionListener(e -> configurarEventoSeleccionarFoto());
        
        vista.getComboCategoriasPlatos().addActionListener(e -> filtrarPlatos());
        
        vista.getBtnDatoBuscarId().addActionListener(e -> buscarPlato());
        vista.getComboEstadoPlatoEd().addActionListener(e-> comboxPlatoActivoInactivo());
        //vista.getComboDisponiblePlatoEd().addActionListener(e-> comboxPlatoDisponible());
        vista.getBtnActualizarPlato().addActionListener(e-> datosActualizarPlato());
        
        vista.getBtnEliminarPlato().addActionListener(e -> eliminarPlato());
        vista.getComboEstadoPlatoEd().addActionListener(e -> {
            if (isUpdatingEstado) {
                return; // Evita procesar cambios programáticos
            }
            comboxPlatoActivoInactivo();
        });
        
        vista.getBtnSeleccionarFotoEd().addActionListener(e -> configurarEventoSeleccionarFotoEd());
        vista.getBtnCargar().addActionListener(e -> cargarInventarioDesdeBD());
        
         // Evento para botón cerrar
       /* vista.getBtnCerrar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                vista.dispose(); // Cierra la ventana
            }
        });*/
        mostrarPanel("usuarios");
    }

    private void mostrarPanel(String nombrePanel) {
        vista.getCardLayout().show(vista.getPanelContenido(), nombrePanel);
        
        // if para cargar todos los usuarios por defecto
        if (nombrePanel.equals("usuarios")) {
            filtrarUsuariosPorDefecto(); 
        }
        if (nombrePanel.equals("Platos")) {
            filtrarPlatoPorDefecto(); // ✅ Llama tu método para mostrar todos los platos
        }
    }
    //-----------obtener datos de formulario usuario y guardar en base datos-----
    private void crearUsuario() {
        String nombre = vista.getNombre();
        String apellido = vista.getApellido();
        int idCedula = vista.getId(); // ahora es int, no JTextField ni String
        String telefono = vista.getTelefono();
        String contrasena = vista.getContrasena();
        String rol = vista.getRol();

        // Validar ID numérico
        if (idCedula == -1) {
            JOptionPane.showMessageDialog(vista, "El ID debe ser un número válido.", "ID inválido", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Validación: verificar que ningún campo esté vacío
        if (nombre.isEmpty() || apellido.isEmpty() || telefono.isEmpty() || contrasena.isEmpty() || rol.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, complete todos los campos.", "Campos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Llamar al modelo (asumo que MoReUs espera un int como idCedula)
        boolean usuarioCreado = MoReUs.insertarUsuario(nombre, apellido, idCedula, telefono, contrasena, rol);

        if (usuarioCreado) {
            JOptionPane.showMessageDialog(vista, "¡Usuario creado exitosamente!", "Éxito", JOptionPane.INFORMATION_MESSAGE);

            // Limpiar campos si se creó exitosamente
            vista.txtNombre.setText("");
            vista.txtApellido.setText("");
            vista.txtId.setText("");
            vista.txtTelefono.setText("");
            vista.txtContrasena.setText("");
        }
    }

    private void filtrarUsuarios() {
        vista.limpiarTabla(); // método que borre las filas del modelo (setRowCount(0))

        String categoriaSeleccionada = vista.getCategoriaSeleccionada(); // Método en Vista para traer el item del combo

        try {
            ResultSet rs = MoReUs.obtenerUsuariosPorCategoria(categoriaSeleccionada);

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("idCedula"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),
                    rs.getString("rol"),
                    rs.getString("estado")
                };
                vista.agregarFilaTabla(fila); // Tu vista debe tener un método para agregar filas
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void filtrarUsuariosPorDefecto() {
        vista.limpiarTabla(); // Borra la tabla primero

        try {
            ResultSet rs = MoReUs.obtenerUsuariosPorCategoria("Todos");

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("idCedula"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("telefono"),
                    rs.getString("rol"),
                    rs.getString("estado")
                };
                vista.agregarFilaTabla(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    //------------METODO PARA BUSCAR USUARIO----------
    private void buscarUsuario() {
        String cedulaTexto = vista.getTxtDatoBuscarCedula().getText().trim();
        vista.getTxtDatoBuscarCedula().setText("");

        // Validación básica: asegurarse de que es un número
        if (!cedulaTexto.matches("\\d+")) {
            JOptionPane.showMessageDialog(vista, "La cédula debe ser numérica.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int cedula = Integer.parseInt(cedulaTexto);

        // Buscar con la cédula entera
        UsuarioPrototipo usuario = MoReUs.buscarPorCedula(cedula);

        if (usuario != null) {
            mostrarPanel("DatosUsuario");

            vista.getTxtDatoCedula().setText(String.valueOf(usuario.getCedula()));
            vista.getTxtDatoNombre().setText(usuario.getNombre());
            vista.getTxtDatoApellido().setText(usuario.getApellido());
            vista.getTxtDatoTelefono().setText(usuario.getTelefono());
            vista.getTxtDatoContrasena().setText(usuario.getContrasena());
            vista.getTxtDatoRol().setText(usuario.getRol());
            vista.getChkEstadoActivoInactivo().setText(String.valueOf(usuario.getEstado()));
        } else {
            JOptionPane.showMessageDialog(vista, "Usuario no encontrado.");
        }
    }

    //--------ELIMINAR USUARIO (DESACTIVAR)------------
    private void eliminarUsuario() {
        String cedulaEliminar = vista.getTxtDatoCedula().getText().trim();
        // Validación básica: asegurarse de que es un número
        if (!cedulaEliminar.matches("\\d+")) {
            JOptionPane.showMessageDialog(vista, "La cédula debe ser numérica.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int cedula = Integer.parseInt(cedulaEliminar);

        boolean resultado = MoReUs.desactivarUsuario(cedula);
        if (resultado) {
            JOptionPane.showMessageDialog(vista, "Usuario desactivado exitosamente.");

            // 🔄 Actualiza el JCheckBox a desmarcado
            vista.getChkEstadoActivoInactivo().setSelected(false);

            // (opcional) recargar tabla si tienes una
            // filtrarUsuarios();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo desactivar el usuario.");
        }
    }
    private void checkboxUsuarioActivoInactivo() {
        JCheckBox chk = vista.getChkEstadoActivoInactivo();
        String cedulaTexto = vista.getTxtDatoCedula().getText(); // Obtenemos el texto

        if (cedulaTexto == null || cedulaTexto.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Debe ingresar una cédula válida.");
            return;
        }

        int cedula;
        try {
            cedula = Integer.parseInt(cedulaTexto); // Conversión segura
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La cédula debe contener solo números.");
            return;
        }

        boolean resultado = false;
        if (chk.isSelected()) {
            chk.setText("Activo");
            resultado = MoReUs.activarUsuario(cedula); // Método que debe aceptar int
        } else {
            chk.setText("Inactivo");
            resultado = MoReUs.desactivarUsuario(cedula);
        }

        if (resultado) {
            JOptionPane.showMessageDialog(null, "Usuario actualizado correctamente.");
            vista.limpiarCamposUsuario();
            mostrarPanel("usuarios");
        } else {
            JOptionPane.showMessageDialog(null, "Error al actualizar el estado del usuario.");
        }
    }

    //---------ACTUALIZAR USUARIO---------------------
    private void actualizarUsuario() {
        try {
            int cedula;
            try {
                cedula = Integer.parseInt(vista.getTxtDatoCedula().getText().trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(vista, "Cédula inválida. Debe ser un número.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            String nombre = vista.getTxtDatoNombre().getText();        
            String apellido = vista.getTxtDatoApellido().getText();
            String contrasena = vista.getTxtDatoContrasena().getText();
            String telefono = vista.getTxtDatoTelefono().getText();      
            String rol = vista.getTxtDatoRol().getText();                
            boolean estado = vista.getChkEstadoActivoInactivo().isSelected();
            UsuarioPrototipo usuario = new UsuarioPrototipo(cedula, nombre, apellido, contrasena, telefono, rol, estado);

            boolean actualizado = MoReUs.actualizarUsuario(usuario);

            if (actualizado) {
                JOptionPane.showMessageDialog(vista, "Usuario actualizado correctamente.");
                filtrarUsuarios(); // Si estás usando una tabla, refresca los datos.
                vista.limpiarCamposUsuario();
                mostrarPanel("usuarios");
            } else {
                JOptionPane.showMessageDialog(vista, "No se pudo actualizar el usuario.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar usuario: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    //------------------------- SECCION PLATOS--------------------------------
    private void crearPlatoRegistrar() {
        String id = vista.getTxtIdPlato().getText().trim();
        String nombre = vista.getTxtNombrePlato().getText().trim();
        String descripcion = vista.getTxtDescripcionPlato().getText().trim();
        String categoria = vista.getCategoriaPlato();
        String disponible = vista.getDisponiblePlato();
        String estado = vista.getEstadoPlato();
        String precioTexto = vista.getTxtPrecioPlato().getText().trim();
        String imagen = vista.getRutaFotoPlato();

        // Validaciones
        if (id.isEmpty() || nombre.isEmpty() || descripcion.isEmpty() || precioTexto.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Todos los campos deben estar completos.");
            return;
        }
        if (categoria.trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una categoría.");
            return;
        }

        int precio;

        try {
            precio = Integer.parseInt(precioTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(vista, "ID y precio deben ser números válidos.");
            return;
        }

        boolean disponibleBool = disponible.trim().toLowerCase().startsWith("s");
        boolean estadoBool = estado.equalsIgnoreCase("Activo");

        // Crear plato
        boolean platoCreado = modRegPlato.insertarPlato(
            id, nombre, precio, descripcion, categoria, disponibleBool, estadoBool, imagen);

        if (platoCreado) {
            JOptionPane.showMessageDialog(vista, "¡Plato registrado exitosamente!");

            vista.mostrarImagenPlato(imagen); // ← AÑADIR ESTA LÍNEA

            vista.limpiarFormularioRegistroPlato();
            mostrarPanel("Platos");
        } else {
            JOptionPane.showMessageDialog(vista, "Error al registrar el plato.");
        }


}
    public void configurarEventoSeleccionarFoto() {
        JFileChooser selector = new JFileChooser();
        int resultado = selector.showOpenDialog(null);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = selector.getSelectedFile();
            String nombreArchivo = archivoSeleccionado.getName();

            // Mostrar información de depuración
            System.out.println("Archivo original: " + archivoSeleccionado.getAbsolutePath());
            System.out.println("Nombre de archivo: " + nombreArchivo);

            // Crear carpeta "imagenes" si no existe
            File carpetaImagenes = new File("imagenes");
            if (!carpetaImagenes.exists()) {
                boolean creada = carpetaImagenes.mkdirs();
                System.out.println("Carpeta 'imagenes' creada: " + creada);
            } else {
                System.out.println("Carpeta 'imagenes' ya existe");
            }

            // Ruta de destino dentro de la carpeta del proyecto
            File archivoDestino = new File(carpetaImagenes, nombreArchivo);
            System.out.println("Ruta destino: " + archivoDestino.getAbsolutePath());

            try {
                Files.copy(
                    archivoSeleccionado.toPath(),
                    archivoDestino.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
                );

                String rutaRelativa = "imagenes/" + nombreArchivo;
                vista.mostrarImagenPlato(rutaRelativa);
                vista.setRutaFotoPlato(rutaRelativa);

                System.out.println("Imagen copiada con éxito a: " + archivoDestino.getAbsolutePath());
            } catch (IOException e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error al copiar la imagen: " + e.getMessage());
            }
        }
    }


        public void mostrarImagenPlato(String ruta) {
            System.out.println("✅ método mostrarImagenPlato fue llamado con ruta: " + ruta);

            File archivoImagen = new File(ruta);
            System.out.println("Ruta absoluta: " + archivoImagen.getAbsolutePath());

            if (archivoImagen.exists()) {
                ImageIcon icono = new ImageIcon(ruta);
                Image imagenEscalada = icono.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
                vista.getTextoFotoPlato().setIcon(new ImageIcon(imagenEscalada));
                vista.getTextoFotoPlato().setText(""); // Borra texto
            } else {
                System.out.println("❌ Imagen no encontrada en: " + archivoImagen.getAbsolutePath());
                vista.getTextoFotoPlato().setIcon(null);
                vista.getTextoFotoPlato().setText("Sin imagen");
            }
        }





    //--------------FILTRAR PLATOS POR CATEGORIAS-----------
    private void filtrarPlatos() {
        vista.limpiarTablaPlatos(); // método que borre las filas del modelo (setRowCount(0))

        String categoriaSeleccionada = vista.getCategoriaPlatoSeleccionada(); // Método en Vista para traer el item del combo

        try {
            ResultSet rs = modRegPlato.obtenerPlatosPorCategoria(categoriaSeleccionada);

            while (rs.next()) {
                Object[] fila = {
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getInt("precio"),
                    rs.getString("descripcion"),
                    rs.getString("categoria"),
                    rs.getString("disponible"),
                    rs.getString("estado")
                };
                vista.agregarFilaTablaPlatos(fila); // Tu vista debe tener un método para agregar filas
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar plato: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    private void filtrarPlatoPorDefecto() {
        vista.limpiarTablaPlatos();// Borra la tabla primero

        try {
            ResultSet rs = modRegPlato.obtenerPlatosPorCategoria("Todos");

            while (rs.next()) {
                Object[] fila = {
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getInt("precio"),
                    rs.getString("descripcion"),
                    rs.getString("categoria"),
                    rs.getString("disponible"),
                    rs.getString("estado")
                };
                vista.agregarFilaTablaPlatos(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(vista, "Error al cargar PLATO: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
     //------------METODO PARA BUSCAR PLATO----------
    private void buscarPlato() {
    String id = vista.getTxtDatoBuscarPlato().getText().trim();
    vista.getTxtDatoBuscarPlato().setText("");

    PlatoPrototipo plato = modRegPlato.buscarPorId(id); // ✅ ahora id es int

    if (plato != null) {
        mostrarPanel("DatosPlato");

        vista.getTxtDatoIdPlatoEd().setText(String.valueOf(plato.getId()));
        vista.getTxtDatoNombrePlatoEd().setText(plato.getNombrePlato());
        vista.getTxtDatoPrecioPlatoEd().setText(String.valueOf(plato.getPrecio()));
        vista.getTxtDatoDescripcionPlatoEd().setText(plato.getDescripcion());

        vista.getComboDisponiblePlatoEd().setSelectedItem(plato.getDisponible() ? "Si" : "No");

        isUpdatingEstado = true;
        vista.getComboEstadoPlatoEd().setSelectedItem(plato.getEstado() ? "Activo" : "Inactivo");
        isUpdatingEstado = false;

        String categoria = plato.getCategoria();
        switch (categoria) {
            case "Chuletas": vista.getRbChuletasEd().setSelected(true); break;
            case "Asados": vista.getRbAsadosEd().setSelected(true); break;
            case "Porciones": vista.getRbPorcionesEd().setSelected(true); break;
            case "Bebidas": vista.getRbBebidasEd().setSelected(true); break;
        }
        System.out.println("¿Existe archivo? " + new File(plato.getImagen()).exists());
        System.out.println("Imagen ruta: " + plato.getImagen());

        vista.mostrarImagenPlatoEd(plato.getImagen());
        
        vista.setRutaFotoPlatoEd(plato.getImagen());

        System.out.println("Ruta de imagen del plato: " + plato.getImagen());
    } else {
        JOptionPane.showMessageDialog(vista, "Plato no encontrado.");
    }
}

    public void configurarEventoSeleccionarFotoEd() {
        String id = vista.getIdPlatoEd();

        JFileChooser selector = new JFileChooser();
        int resultado = selector.showOpenDialog(null);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = selector.getSelectedFile();
            String nombreOriginal = archivoSeleccionado.getName();
            String extension = nombreOriginal.substring(nombreOriginal.lastIndexOf("."));
            String nombreSinExtension = nombreOriginal.substring(0, nombreOriginal.lastIndexOf("."));

            String nombreUnico = nombreSinExtension + "_" + id + extension;
            String rutaDestino = "Img/" + nombreUnico;

            try {
                File carpeta = new File("Img");
                if (!carpeta.exists()) {
                    carpeta.mkdirs();
                }

                Files.copy(archivoSeleccionado.toPath(), Paths.get(rutaDestino), StandardCopyOption.REPLACE_EXISTING);

                vista.mostrarImagenPlatoEd(rutaDestino);
                vista.setRutaFotoPlatoEd(rutaDestino);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(null, "Error al copiar la imagen: " + ex.getMessage());
            }
        }
    }


    public void mostrarImagenPlatoEd(String ruta) {
        File file = new File(ruta);
        System.out.println("Ruta recibida: " + ruta);
        System.out.println("¿Existe? " + file.exists());
        System.out.println("Ruta absoluta: " + file.getAbsolutePath());

        if (file.exists()) {
            ImageIcon icono = new ImageIcon(ruta);
            Image imagenEscalada = icono.getImage().getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            vista.getTextoFotoPlatoEdit().setIcon(new ImageIcon(imagenEscalada));
            vista.getTextoFotoPlatoEdit().setText("");
        } else {
            System.out.println("❌ No se encontró la imagen en: " + file.getAbsolutePath());
            vista.getTextoFotoPlatoEdit().setIcon(null);
            vista.getTextoFotoPlatoEdit().setText("Sin imagen");
        }
    }


    private void eliminarPlato() {
        String id = vista.getTxtDatoIdPlatoEd().getText().trim();
        System.out.println("id del plato: " + id);

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "No se encontró el ID del plato. Por favor, seleccione uno.");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            vista,
            "¿Está seguro de que desea desactivar este plato?",
            "Confirmar desactivación",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

       

        // Llamar al método que desactiva el plato con el ID entero
        boolean resultado = modRegPlato.desactivarPlato(id);

        if (resultado) {
            vista.getComboEstadoPlatoEd().setSelectedItem("Inactivo");
            filtrarPlatos();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo desactivar el plato. Verifique el ID.");
        }
    }

    private void comboxPlatoActivoInactivo() {
    if (isUpdatingEstado) {
        return; // 🚫 Evita ejecutar si se está actualizando programáticamente
    }

    String estadoSeleccionado = (String) vista.getComboEstadoPlatoEd().getSelectedItem();
    String id = vista.getTxtDatoIdPlatoEd().getText();

    if (id == null || id.trim().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Debe ingresar o seleccionar un ID de plato válido.");
        return;
    }

    if ("Activo".equals(estadoSeleccionado)) {
        JOptionPane.showMessageDialog(null, "El plato está activo. No se realizó ningún cambio.");
    } else {
        boolean desactivado = modRegPlato.desactivarPlato(id);  // ← ya es int

        if (desactivado) {
            JOptionPane.showMessageDialog(null, "Plato desactivado correctamente.");
            isUpdatingEstado = true;
            vista.getComboEstadoPlatoEd().setSelectedItem("Inactivo");
            isUpdatingEstado = false;
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo desactivar el plato.");
        }

        vista.limpiarCamposPlatoEd();
        mostrarPanel("Platos");
    }
}


    private void datosActualizarPlato() {
     try {
         // Obtener datos desde la vista
         String id = vista.getTxtDatoIdPlatoEd().getText().trim();
         String nombre = vista.getTxtDatoNombrePlatoEd().getText().trim();
         String precioTexto = vista.getTxtDatoPrecioPlatoEd().getText().trim();
         String descripcion = vista.getTxtDatoDescripcionPlatoEd().getText().trim();
         String categoria = vista.getCategoriaPlatoEd();
         String disponibleStr = (String) vista.getComboDisponiblePlatoEd().getSelectedItem();
         String estadoStr = (String) vista.getComboEstadoPlatoEd().getSelectedItem();
         String imagen = vista.getRutaFotoPlatoEd();

         // Validar campos obligatorios
         if (id.isEmpty() || nombre.isEmpty() || precioTexto.isEmpty() || descripcion.isEmpty() || categoria.trim().isEmpty()) {
             JOptionPane.showMessageDialog(vista, "Todos los campos deben estar completos.");
             return;
         }

         // Validar que el precio sea un número entero válido y positivo
         int precio;
         try {
             precio = Integer.parseInt(precioTexto);
             if (precio < 0) {
                 JOptionPane.showMessageDialog(vista, "El precio debe ser un número positivo.");
                 return;
             }
         } catch (NumberFormatException e) {
             JOptionPane.showMessageDialog(vista, "El precio debe ser un número válido.");
             return;
         }

         // Validar disponible
         boolean disponible = disponibleStr != null && 
             (disponibleStr.trim().equalsIgnoreCase("sí") || disponibleStr.trim().equalsIgnoreCase("si"));

         // Validar estado
         boolean estado = estadoStr != null && estadoStr.trim().equalsIgnoreCase("activo");

         // Validar imagen
         if (imagen == null || imagen.trim().isEmpty()) {
             JOptionPane.showMessageDialog(vista, "Debe seleccionar una imagen para el plato.");
             return;
         }

         // Crear el objeto Plato
         PlatoPrototipo plato = new PlatoPrototipo(nombre, id, descripcion, precio, categoria, disponible, estado, imagen);

         // Actualizar el plato
         boolean platoActualizado = modRegPlato.actualizarPlato(plato);

         if (platoActualizado) {
             JOptionPane.showMessageDialog(vista, "Plato actualizado correctamente.");
             filtrarPlatos();
             vista.limpiarCamposPlatoEd();
             mostrarPanel("Platos");
         } else {
             JOptionPane.showMessageDialog(vista, "No se pudo actualizar el plato.");
         }

     } catch (Exception e) {
         JOptionPane.showMessageDialog(vista, "Error al actualizar plato: " + e.getMessage());
         e.printStackTrace();
     }
 }



   public void seleccionarImagenPlato() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar imagen");
        fileChooser.setFileSelectionMode(JFileChooser.FILES_ONLY);
        fileChooser.setFileFilter(new FileNameExtensionFilter("Imágenes", "jpg", "jpeg", "png", "gif"));

        int resultado = fileChooser.showOpenDialog(null);

        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoSeleccionado = fileChooser.getSelectedFile();
            if (archivoSeleccionado.exists()) {
                String rutaImagen = archivoSeleccionado.getAbsolutePath();

                // Escalar y mostrar imagen en JLabel
                ImageIcon icono = new ImageIcon(rutaImagen);
                Image imagen = icono.getImage().getScaledInstance(
                    vista.getLblFotoPlatoEd().getWidth(),
                    vista.getLblFotoPlatoEd().getHeight(),
                    Image.SCALE_SMOOTH
                );
                vista.getLblFotoPlatoEd().setIcon(new ImageIcon(imagen));
                vista.getLblFotoPlatoEd().setText(""); // Borra el texto

                // Guarda la ruta como propiedad del JLabel
                vista.getLblFotoPlatoEd().setName(rutaImagen);

                // Puedes opcionalmente guardar la ruta en una variable de la vista
                vista.setRutaFotoPlatoEd(rutaImagen);
            } else {
                JOptionPane.showMessageDialog(null, "El archivo seleccionado no existe.");
            }
        }
    }
    private void cargarInventarioDesdeBD() {
        DefaultTableModel modeloTabla = vista.getModeloInventario();
        modeloTabla.setRowCount(0); // Limpia la tabla

        List<ProductoCadenaID> productos = modeloInventario.obtenerTodosLosProductos();
        for (ProductoCadenaID producto : productos) {
            Object[] fila = {
                producto.getNombre(),
                producto.getCantidad(),
                producto.getPrecio()
            };
            modeloTabla.addRow(fila);
        }
    }

}
