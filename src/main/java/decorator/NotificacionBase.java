package decorator;

public class NotificacionBase implements Notificacion {

    private String destinatario;

    public NotificacionBase(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[NOTIFICACIÓN] Para: " + destinatario + " | Mensaje: " + mensaje);
    }

    @Override
    public String getDescripcion() {
        return "Notificación básica";
    }
}
