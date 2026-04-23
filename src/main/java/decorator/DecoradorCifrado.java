package decorator;

import java.util.Base64;

public class DecoradorCifrado extends DecoradorNotificacion {

    public DecoradorCifrado(Notificacion notificacion) {
        super(notificacion);
    }

    @Override
    public void enviar(String mensaje) {
        String mensajeCifrado = Base64.getEncoder().encodeToString(mensaje.getBytes());
        System.out.println("[CIFRADO] Mensaje cifrado: " + mensajeCifrado);
        super.enviar(mensaje);
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Cifrado";
    }
}