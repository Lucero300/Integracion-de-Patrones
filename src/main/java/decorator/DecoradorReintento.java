package decorator;

public class DecoradorReintento extends DecoradorNotificacion {

    private int maxReintentos;

    public DecoradorReintento(Notificacion notificacion, int maxReintentos) {
        super(notificacion);
        this.maxReintentos = maxReintentos;
    }

    @Override
    public void enviar(String mensaje) {
        for (int intento = 1; intento <= maxReintentos; intento++) {
            try {
                System.out.println("[REINTENTO] Intento " + intento + " de " + maxReintentos);
                super.enviar(mensaje);
                return; 
            } catch (Exception e) {
                System.out.println("[REINTENTO] Falló intento " + intento + ": " + e.getMessage());
            }
        }
        System.out.println("[REINTENTO] Se agotaron los " + maxReintentos + " intentos.");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Reintento(x" + maxReintentos + ")";
    }
}
