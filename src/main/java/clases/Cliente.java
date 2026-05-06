package Clases;

import javax.swing.JOptionPane;

public class Cliente {
    private String nombre;

    public Cliente(String nombre) {
        this.nombre = nombre;
    }

    public Pedido hacerPedido() {
        JOptionPane.showMessageDialog(null, nombre + " está realizando un pedido.");
        Pedido pedido = new Pedido();
        return pedido;
    }

    public String getNombre() {
        return nombre;
    }
}

