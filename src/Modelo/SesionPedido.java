
package Modelo;

public class SesionPedido {
    private static String codigoPedidoActual;

    public static void setCodigoPedidoActual(String codigo) {
        codigoPedidoActual = codigo;
    }

    public static String getCodigoPedidoActual() {
        return codigoPedidoActual;
    }
}
