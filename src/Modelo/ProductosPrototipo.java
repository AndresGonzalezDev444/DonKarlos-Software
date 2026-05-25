
package Modelo;

public class ProductosPrototipo {
    private int id;
    private String nombre;
    private int cantidad;
    private double precio;
    
   
    
    public ProductosPrototipo(int id, String nombre, int cantidad, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    ProductosPrototipo(String nombre, int cantidad, double precio) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }
}

