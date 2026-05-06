package ni.edu.uam;

public class Cafeteria {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Ana");
        Cajero cajero = new Cajero("Luis");
        Cocina cocina = new Cocina("Pedro");

        Pedido pedido = cliente.realizarPedido();
        cajero.registrarPedido(pedido);
        cajero.enviarPedidoACocina(pedido, cocina);
        cajero.notificarCliente(cliente, pedido);
    }
}

