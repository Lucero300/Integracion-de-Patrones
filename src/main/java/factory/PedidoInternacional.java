package factory;

public class PedidoInternacional extends Pedido {

    private String paisDestino;

    public PedidoInternacional(String id, String cliente, double pesoKg, double distanciaKm, String paisDestino) {
        super(id, cliente, pesoKg, distanciaKm);
        this.paisDestino = paisDestino;
        System.out.println("[FACTORY] Pedido Internacional creado: " + id + " → " + paisDestino);
    }

    @Override
    public String getTipo() {
        return "PedidoInternacional(" + paisDestino + ")";
    }
}
