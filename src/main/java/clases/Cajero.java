package ni.edu.uam;

public class Cajero {
    private String nombre;

    public Cajero(String nombre) {
        this.nombre = nombre;
    }

    public void registrarPedido(Pedido pedido) {
        System.out.println("Cajero " + nombre + " registra el pedido.");
    }

    public void enviarPedidoACocina(Pedido pedido, Cocina cocina) {
        cocina.procesarPedido(pedido);
    }

    public void notificarCliente(Cliente cliente, Pedido pedido) {
        cliente.recibirNotificacion("Tu pedido está " + pedido.getEstado());
    }
}
