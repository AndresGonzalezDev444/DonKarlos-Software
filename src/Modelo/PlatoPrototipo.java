
package Modelo;

import java.sql.ResultSet;

public class PlatoPrototipo { 
    private String  id;
    private String nombre;
    private int precio;
    private String descripcion;
    private String categoria;
    private Boolean disponible;
    private Boolean estado;
    private String imagen;
    private int cantidad;

    // Constructor vacío
    public PlatoPrototipo() {}
    
    public PlatoPrototipo(int cantidad, String nombre) {
        
        this.cantidad = cantidad;
        this.nombre = nombre;
    }
    
    public PlatoPrototipo(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
        System.out.println("Constructor Plato -> nombre: " + nombre + " | precio: " + precio);
    }

    // Constructor con parámetros (opcional)
    public PlatoPrototipo(String nombre, String  id, String descripcion,int precio, String categoria, boolean disponible, boolean estado, String imagen) {
        this.id = id; 
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.categoria = categoria;     
        this.disponible = disponible;
        this.estado = estado;
        this.imagen = imagen;
    }
    // ✅ Constructor reducido para vistas o consultas básicas
    public PlatoPrototipo(String  id, String nombre, String descripcion, int precio, String imagen, String categoria) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.imagen = imagen;
        this.categoria = categoria;
    }   
     // Getters y setters
    public String  getId() {
        return id;
    }
    public void setId(String  id) {
        this.id = id;
    }
    public String getNombrePlato() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getPrecio() {
        return precio;
    }
    public void setPrecio(int precio) {
        this.precio = precio;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    public Boolean getDisponible() {
        return disponible;
    }
    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
    public Boolean getEstado() {
        return estado;
    }
    public void setEstado(Boolean estado) {
        this.estado = estado;
    }
    public String getImagen() {
        return imagen;
    }
    public void setImagen(String imagen) {
        this.imagen = imagen;
    }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

}

