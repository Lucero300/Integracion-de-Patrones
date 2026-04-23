package factory;

import observer.ObservadorPedido;
import strategy.EstrategiaEnvio;

import java.util.ArrayList;
import java.util.List;

public abstract class Pedido {

    protected String id;
    protected String cliente;
    protected double pesoKg;
    protected double distanciaKm;
    protected String estado;
    protected EstrategiaEnvio estrategiaEnvio;

    private List<ObservadorPedido> observadores = new ArrayList<>();

    public Pedido(String id, String cliente, double pesoKg, double distanciaKm) {
        this.id = id;
        this.cliente = cliente;
        this.pesoKg = pesoKg;
        this.distanciaKm = distanciaKm;
        this.estado = "CREADO";
    }

    public void agregarObservador(ObservadorPedido obs) {
        observadores.add(obs);
    }

    public void removerObservador(ObservadorPedido obs) {
        observadores.remove(obs);
    }

    private void notificarObservadores() {
        for (ObservadorPedido obs : observadores) {
            obs.actualizar(id, estado);
        }
    }

    public void cambiarEstado(String nuevoEstado) {
        System.out.println("\n>> Pedido " + id + ": " + estado + " → " + nuevoEstado);
        this.estado = nuevoEstado;
        notificarObservadores();
    }

    public void setEstrategiaEnvio(EstrategiaEnvio estrategia) {
        this.estrategiaEnvio = estrategia;
        System.out.println(">> Estrategia cambiada a: " + estrategia.getNombre());
    }

    public double calcularCostoEnvio() {
        if (estrategiaEnvio == null) throw new IllegalStateException("No hay estrategia de envío definida.");
        return estrategiaEnvio.calcularCosto(pesoKg, distanciaKm);
    }

    public abstract String getTipo();

    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public String getEstado() { return estado; }

    @Override
    public String toString() {
        return getTipo() + " [id=" + id + ", cliente=" + cliente + ", estado=" + estado + "]";
    }
}
