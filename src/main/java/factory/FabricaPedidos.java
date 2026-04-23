package factory;

public class FabricaPedidos {

    private FabricaPedidos() {}

    public static Pedido crearPedido(String tipo, String id, String cliente,
                                      double pesoKg, double distanciaKm, String... extras) {
        switch (tipo.toUpperCase()) {
            case "NACIONAL":
                return new PedidoNacional(id, cliente, pesoKg, distanciaKm);
            case "INTERNACIONAL":
                String pais = (extras.length > 0) ? extras[0] : "Desconocido";
                return new PedidoInternacional(id, cliente, pesoKg, distanciaKm, pais);
            default:
                throw new IllegalArgumentException("Tipo de pedido desconocido: " + tipo);
        }
    }
}
