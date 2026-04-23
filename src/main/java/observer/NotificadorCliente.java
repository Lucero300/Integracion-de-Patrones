package observer;

public class NotificadorCliente implements ObservadorPedido {

    private String nombreCliente;

    public NotificadorCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    @Override
    public void actualizar(String idPedido, String nuevoEstado) {
        System.out.println("[CLIENTE] " + nombreCliente + " - Tu pedido " + idPedido + " cambió a: " + nuevoEstado);
    }
}
