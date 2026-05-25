package Modelo;

public class FacturaPrototipo {
    private int id;
    private String codigoPedido;
    private int mesa;
    private String nombreCliente;
    private int total;
    private String estado;
    private int cedulaId;
    private int usuarioId;
    private String fecha;

    public FacturaPrototipo() {
    }

    public FacturaPrototipo(String codigoPedido, int cedulaId, int mesa, String nombreCliente, int total, String estado) {
        this.codigoPedido = codigoPedido;
        this.cedulaId = cedulaId;
        this.mesa = mesa;
        this.nombreCliente = nombreCliente;
        this.total = total;
        this.estado = estado;
    }

    // Getters y Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(String codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public int getMesa() {
        return mesa;
    }

    public void setMesa(int mesa) {
        this.mesa = mesa;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getCedulaId() {
        return cedulaId;
    }

    public void setCedulaId(int cedulaId) {
        this.cedulaId = cedulaId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}

