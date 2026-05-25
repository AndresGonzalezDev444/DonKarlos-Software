package Modelo;

public class DetallePedidoPrototipo {
    private int platoId;
    
    private int cantidad;
    private String nombre;
    private int precio;

    // Constructor vacío
    public DetallePedidoPrototipo(int cantidad, String nombre) {
        this.cantidad = cantidad;
        this.nombre = nombre;
    
    }

    // Constructor con parámetros (opcional)
    public DetallePedidoPrototipo(int platoId, String nombre, int cantidad, int precio) {
        this.platoId = platoId;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
    }

    // Getters
    public int getPlatoId() {
        return platoId;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public int getPrecio() {
        return precio;
    }

    // Setters
    public void setPlatoId(int platoId) {
        this.platoId = platoId;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void setPrecio(int precio) {
        this.precio = precio;
    }
}
