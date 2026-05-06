package ni.edu.uam;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<Producto> productos;
    private String estado;

    public Pedido() {
        productos = new ArrayList<>();
        estado = "Pendiente";
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void cambiarEstado(String nuevoEstado) {
        estado = nuevoEstado;
    }

    public String getEstado() { return estado; }
    public ArrayList<Producto> getProductos() { return productos; }
}

