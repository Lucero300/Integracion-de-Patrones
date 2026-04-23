package decorator;

public class DecoradorLogging extends DecoradorNotificacion {

    public DecoradorLogging(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[LOG] Enviando notificación: " + mensaje);
        super.enviar(mensaje);
        System.out.println("[LOG] Notificación enviada exitosamente.");
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Logging";
    }
}