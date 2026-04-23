package strategy;

import singleton.ConfiguracionSistema;

public class EnvioProgramado implements EstrategiaEnvio {

    private String fechaEntrega;

    public EnvioProgramado(String fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    @Override
    public double calcularCosto(double pesoKg, double distanciaKm) {
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        double base = (pesoKg * 2000) + (distanciaKm * 80);
        return base * (1 + config.getImpuesto()) * (1 - config.getDescuento());
    }

    @Override
    public String getNombre() {
        return "Envío Programado para: " + fechaEntrega;
    }
}