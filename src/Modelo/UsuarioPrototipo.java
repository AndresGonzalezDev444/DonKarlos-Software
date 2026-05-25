
package Modelo;

public class UsuarioPrototipo {
    private String rol;
    private int cedula;
    private String nombre;
    private String apellido;
    private String telefono;
    private String contraseña;
    private Boolean estado;

    // Constructor vacío
    public UsuarioPrototipo() {}

    // Constructor con parámetros (opcional)
    public UsuarioPrototipo(int cedula,  String nombre,String apellido,  String contraseña,String telefono,  String rol, Boolean estado) {
        this.cedula = cedula; 
        this.nombre = nombre;
        this.apellido = apellido;
        this.contraseña = contraseña;
        this.telefono = telefono;     
        this.rol = rol;
        this.estado = estado;
    }

    // Getters y Setters
    public String getRol() {
        return rol;
    }
    public void setRol(String  rol) {
        this.rol = rol;
    }
    public int getCedula() {
        return cedula;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getContrasena() {
        return contraseña;
    }

    public void setContrasena(String clave) {
        this.contraseña = clave;
    }
    public boolean getEstado() {
        return estado;
    }
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
}


