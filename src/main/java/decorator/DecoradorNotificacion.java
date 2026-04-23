package decorator;

public abstract class DecoradorNotificacion implements Notificacion {

    protected Notificacion notificacionWrapped;

    public DecoradorNotificacion(Notificacion notificacion) {
        this.notificacionWrapped = notificacion;
    }

    @Override
    public void enviar(String mensaje) {
        notificacionWrapped.enviar(mensaje);
    }

    @Override
    public String getDescripcion() {
        return notificacionWrapped.getDescripcion();
    }
}
