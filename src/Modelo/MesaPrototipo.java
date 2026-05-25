
package Modelo;

public class MesaPrototipo {
    private int numero;
    private String estado;

    // Constructor
    public MesaPrototipo(int numero, String estado) {
        this.numero = numero;
        this.estado = estado;
    }

    // Getters y Setters
    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Mesa " + numero + " - " + estado;
    }

}


