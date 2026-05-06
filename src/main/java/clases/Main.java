package ni.edu.uam;

import Clases.Cajero;
import Clases.Cliente;
import Clases.Cocina;
import Clases.Pedido;
import Clases.Producto;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {

        String nombreCliente = JOptionPane.showInputDialog("Ingrese el nombre del cliente:");
        String nombreCajero = JOptionPane.showInputDialog("Ingrese el nombre del cajero:");

        Cliente cliente = new Cliente(nombreCliente);
        Cajero cajero = new Cajero(nombreCajero);
        Cocina cocina = new Cocina();

        Pedido pedido = cliente.hacerPedido();

        cajero.recibirPedido(cliente);

        int cantidadProductos = Integer.parseInt(
                JOptionPane.showInputDialog("¿Cuántos productos desea agregar al pedido?")
        );

        for (int i = 1; i <= cantidadProductos; i++) {
            String nombreProducto = JOptionPane.showInputDialog("Ingrese el nombre del producto #" + i + ":");

            double precioProducto = Double.parseDouble(
                    JOptionPane.showInputDialog("Ingrese el precio del producto #" + i + ":")
            );

            Producto producto = new Producto(nombreProducto, precioProducto);
            pedido.agregarProducto(producto);

            JOptionPane.showMessageDialog(null,
                    "Producto agregado al pedido:\n" + producto.mostrarProducto());
        }

        JOptionPane.showMessageDialog(null, pedido.mostrarPedido());

        cajero.enviarACocina(pedido, cocina);

        cajero.notificarCliente(cliente, pedido);

        JOptionPane.showMessageDialog(null, pedido.mostrarPedido());
    }
}