package factory;

public class PedidoNacional extends Pedido {

    public PedidoNacional(String id, String cliente, double pesoKg, double distanciaKm) {
        super(id, cliente, pesoKg, distanciaKm);
        System.out.println("[FACTORY] Pedido Nacional creado: " + id);
    }

    @Override
    public String getTipo() {
        return "PedidoNacional";
    }
}
