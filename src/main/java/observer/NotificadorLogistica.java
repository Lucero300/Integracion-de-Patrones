package observer;

public class NotificadorLogistica implements ObservadorPedido {

    @Override
    public void actualizar(String idPedido, String nuevoEstado) {
        System.out.println("[LOGÍSTICA] Pedido " + idPedido + " requiere atención. Nuevo estado: " + nuevoEstado);
    }
}
